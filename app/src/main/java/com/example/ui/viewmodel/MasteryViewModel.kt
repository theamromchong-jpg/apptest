package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.EnglishMasteryApp
import com.example.data.local.PreloadedVocabularyData
import com.example.data.model.Badge
import com.example.data.model.Certificate
import com.example.data.model.CountryLeaderboard
import com.example.data.model.FriendItem
import com.example.data.model.LeaderboardUser
import com.example.data.model.PlacementQuestion
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType
import com.example.data.model.ScholarshipInterviewQuestion
import com.example.data.model.UserProfile
import com.example.data.model.VocabularyEntity
import com.example.ui.state.ActiveModal
import com.example.ui.state.AppUiState
import com.example.ui.state.GlobalSubTab
import com.example.ui.state.LearnSubTab
import com.example.ui.state.MotivationalQuote
import com.example.ui.state.NavigationTab
import com.example.ui.state.SettingsSection
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MasteryViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as EnglishMasteryApp
    private val vocabDao = app.database.vocabularyDao()
    private val profileDao = app.database.userProfileDao()
    private val audioService = app.audioService
    private val geminiService = app.geminiTutorService

    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private val quotesList = listOf(
        MotivationalQuote(
            "Every word you learn is another step toward your international future.",
            "រាល់ពាក្យដែលអ្នករៀន គឺជាជំហានមួយទៀតឆ្ពោះទៅកាន់អនាគតអន្តរជាតិរបស់អ្នក។"
        ),
        MotivationalQuote(
            "Your English can open doors to opportunities around the world.",
            "ភាសាអង់គ្លេសរបស់អ្នកអាចបើកទ្វារទៅកាន់ឱកាសដ៏អស្ចារ្យជុំវិញពិភពលោក។"
        ),
        MotivationalQuote(
            "Small progress every day creates big results.",
            "វឌ្ឍនភាពបន្តិចបន្តួចជារៀងរាល់ថ្ងៃ នឹងបង្កើតបាននូវលទ្ធផលដ៏មហិមា។"
        ),
        MotivationalQuote(
            "Don't be afraid of mistakes. Mistakes are part of learning.",
            "កុំខ្លាចកំហុស។ កំហុសគឺជាចំណែកដ៏សំខាន់នៃការរៀនសូត្រ។"
        ),
        MotivationalQuote(
            "Learn today. Study abroad tomorrow.",
            "រៀននៅថ្ងៃនេះ ដើម្បីក្លាយជានិស្សិតអាហារូបករណ៍នៅក្រៅប្រទេសថ្ងៃស្អែក។"
        ),
        MotivationalQuote(
            "Your scholarship journey starts with the words you learn today.",
            "ដំណើរស្វែងរកអាហារូបករណ៍របស់អ្នក ចាប់ផ្តើមពីពាក្យដែលអ្នករៀននៅថ្ងៃនេះ។"
        ),
        MotivationalQuote(
            "You are becoming better every single day.",
            "អ្នកកំពុងតែអភិវឌ្ឍខ្លួនឱ្យកាន់តែពូកែ និងអស្ចារ្យឡើងជារៀងរាល់ថ្ងៃ។"
        )
    )

    init {
        observeUserProfile()
        observeVocabularyCount()
        observeVocabularyList()
        observeAudioPlayback()
        setupBadgesAndCertificates()
        setupLeaderboards()
        setupInterviewQuestions()
        startQuoteRotation()
        enforceDatabaseCapacityOnLaunch()
    }

    private fun enforceDatabaseCapacityOnLaunch() {
        viewModelScope.launch(Dispatchers.IO) {
            vocabDao.enforceCapacityAndCleanup(PreloadedVocabularyData.MAX_VOCABULARY_WORDS)
        }
    }

    private fun observeUserProfile() {
        viewModelScope.launch {
            profileDao.getUserProfileFlow().collectLatest { profile ->
                if (profile != null) {
                    _uiState.update { it.copy(userProfile = profile) }
                }
            }
        }
    }

    private fun observeVocabularyCount() {
        viewModelScope.launch {
            vocabDao.getTotalCountFlow().collectLatest { count ->
                _uiState.update { it.copy(totalWordsCount = count) }
            }
        }
    }

    private fun observeVocabularyList() {
        viewModelScope.launch {
            vocabDao.getAllVocabularyFlow().collectLatest { list ->
                _uiState.update { state ->
                    val wordOfDay = list.firstOrNull { it.id == "sch_opportunity_b1" } ?: list.firstOrNull()
                    val weak = list.filter { it.status == "WEAK" }
                    val mastered = list.filter { it.status == "MASTERED" }
                    val srsDue = list.filter { it.nextReviewTimestamp > 0 && it.nextReviewTimestamp <= System.currentTimeMillis() }
                    
                    state.copy(
                        vocabularyList = list,
                        filteredVocabularyList = applyFilters(list, state.searchQuery, state.selectedCefrFilter, state.selectedCategoryFilter),
                        wordOfTheDay = wordOfDay,
                        weakWordsList = weak,
                        masteredWordsList = mastered,
                        srsDueList = srsDue
                    )
                }
            }
        }
    }

    private fun observeAudioPlayback() {
        viewModelScope.launch {
            audioService.isPlaying.collectLatest { playing ->
                _uiState.update { it.copy(isAudioPlaying = playing) }
            }
        }
        viewModelScope.launch {
            audioService.playbackSpeed.collectLatest { speed ->
                _uiState.update { it.copy(audioSpeed = speed) }
            }
        }
    }

    private fun applyFilters(
        list: List<VocabularyEntity>,
        query: String,
        cefr: String?,
        category: String?
    ): List<VocabularyEntity> {
        return list.filter { word ->
            val matchesQuery = query.isBlank() ||
                    word.word.contains(query, ignoreCase = true) ||
                    word.khmer.contains(query, ignoreCase = true) ||
                    word.simpleMeaning.contains(query, ignoreCase = true)
            val matchesCefr = cefr == null || word.cefr.equals(cefr, ignoreCase = true)
            val matchesCategory = category == null || word.category.equals(category, ignoreCase = true)
            matchesQuery && matchesCefr && matchesCategory
        }
    }

    fun setNavigationTab(tab: NavigationTab) {
        _uiState.update { it.copy(currentTab = tab, activeModal = ActiveModal.NONE) }
    }

    fun setLearnSubTab(subTab: LearnSubTab) {
        _uiState.update { it.copy(learnSubTab = subTab) }
        if (subTab == LearnSubTab.PROGRESSION) {
            loadProgressionGroup("prog_help")
        }
    }

    fun setGlobalSubTab(subTab: GlobalSubTab) {
        _uiState.update { it.copy(globalSubTab = subTab) }
    }

    fun openModal(modal: ActiveModal) {
        _uiState.update { it.copy(activeModal = modal) }
    }

    fun closeModal() {
        _uiState.update { it.copy(activeModal = ActiveModal.NONE) }
        audioService.stop()
    }

    fun selectWord(word: VocabularyEntity) {
        _uiState.update { it.copy(selectedWord = word, activeModal = ActiveModal.WORD_DETAIL) }
    }

    fun loadProgressionGroup(group: String) {
        viewModelScope.launch {
            vocabDao.getProgressionGroup(group).collectLatest { items ->
                _uiState.update { it.copy(currentProgressionList = items) }
            }
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredVocabularyList = applyFilters(state.vocabularyList, query, state.selectedCefrFilter, state.selectedCategoryFilter)
            )
        }
    }

    fun setCefrFilter(cefr: String?) {
        _uiState.update { state ->
            state.copy(
                selectedCefrFilter = cefr,
                filteredVocabularyList = applyFilters(state.vocabularyList, state.searchQuery, cefr, state.selectedCategoryFilter)
            )
        }
    }

    // Audio Actions
    fun playUs(text: String) {
        audioService.playUsAudio(text)
    }

    fun playUk(text: String) {
        audioService.playUkAudio(text)
    }

    fun playKhmer(text: String) {
        audioService.playKhmerAudio(text)
    }

    fun openSettings(section: SettingsSection = SettingsSection.ALL) {
        _uiState.update { it.copy(activeModal = ActiveModal.SETTINGS_VIEW, activeSettingsSection = section) }
    }

    fun saveEditedProfile(newProfile: UserProfile) {
        viewModelScope.launch {
            // Preserve learning progress attributes strictly
            val current = _uiState.value.userProfile
            val preserved = newProfile.copy(
                id = current.id,
                xp = current.xp,
                level = current.level,
                streakDays = current.streakDays,
                todayWordsLearned = current.todayWordsLearned,
                totalWordsLearned = current.totalWordsLearned,
                totalWordsMastered = current.totalWordsMastered,
                globalRank = current.globalRank,
                countryRank = current.countryRank,
                weeklyScore = current.weeklyScore,
                missionWordsLearned = current.missionWordsLearned,
                missionQuestionsDone = current.missionQuestionsDone,
                missionPronunciations = current.missionPronunciations,
                missionSentenceChallenge = current.missionSentenceChallenge,
                missionClaimed = current.missionClaimed
            )

            profileDao.updateProfile(preserved)
            _uiState.update {
                it.copy(
                    userProfile = preserved,
                    activeModal = ActiveModal.ACCOUNT_PANEL,
                    toastMessage = if (preserved.appLanguage == "KM") "✅ បានកែប្រែព័ត៌មានគណនីរួចរាល់" else "✅ PROFILE UPDATED"
                )
            }
            updateLeaderboardForCountry(preserved.country, preserved.countryFlag, preserved.name, preserved.avatarId)
        }
    }

    fun updateProfileSetting(toastMsg: String? = null, transform: UserProfile.() -> UserProfile) {
        viewModelScope.launch {
            val current = _uiState.value.userProfile
            val updated = current.transform().copy(
                id = current.id,
                xp = current.xp,
                level = current.level,
                streakDays = current.streakDays,
                todayWordsLearned = current.todayWordsLearned,
                totalWordsLearned = current.totalWordsLearned,
                totalWordsMastered = current.totalWordsMastered,
                weeklyScore = current.weeklyScore
            )
            profileDao.updateProfile(updated)
            val msg = toastMsg ?: if (updated.appLanguage == "KM") "✅ បានរក្សាទុកការកំណត់" else "✅ SAVED"
            _uiState.update {
                it.copy(userProfile = updated, toastMessage = msg)
            }
        }
    }

    fun updateAppLanguage(lang: String) {
        viewModelScope.launch {
            profileDao.setAppLanguage(lang)
            _uiState.update {
                it.copy(
                    userProfile = it.userProfile.copy(appLanguage = lang),
                    toastMessage = if (lang == "KM") "✅ បានប្តូរទៅភាសាខ្មែរ" else "✅ App language set to English"
                )
            }
        }
    }

    fun updatePreferredAccent(accent: String) {
        viewModelScope.launch {
            val safeAccent = if (accent.uppercase() == "UK") "UK" else "US"
            profileDao.setPreferredAccent(safeAccent)
            _uiState.update {
                it.copy(
                    userProfile = it.userProfile.copy(preferredAccent = safeAccent),
                    toastMessage = if (it.userProfile.appLanguage == "KM")
                        "✅ បានប្តូរការបញ្ចេញសំឡេងទៅ ${if (safeAccent == "US") "អាមេរិក" else "អង់គ្លេស"}"
                    else
                        "✅ Preferred accent changed to ${if (safeAccent == "US") "American English" else "British English"}"
                )
            }
        }
    }

    fun updateAudioSpeed(speed: Float) {
        audioService.setSpeed(speed)
        _uiState.update {
            it.copy(
                audioSpeed = speed,
                toastMessage = "✅ Audio speed set to ${speed}x"
            )
        }
    }

    fun resetLearningProgress() {
        viewModelScope.launch {
            profileDao.resetLearningProgress()
            vocabDao.resetAllProgress()
            val current = _uiState.value.userProfile
            val resetProfile = current.copy(
                xp = 0,
                level = 1,
                streakDays = 0,
                todayWordsLearned = 0,
                totalWordsLearned = 0,
                totalWordsMastered = 0,
                weeklyScore = 0,
                missionWordsLearned = 0,
                missionQuestionsDone = 0,
                missionPronunciations = 0,
                missionSentenceChallenge = false,
                missionClaimed = false
            )
            _uiState.update {
                it.copy(
                    userProfile = resetProfile,
                    toastMessage = if (resetProfile.appLanguage == "KM") "⚠️ វឌ្ឍនភាពសិក្សាត្រូវបានកំណត់ឡើងវិញ" else "⚠️ Learning progress reset successfully"
                )
            }
        }
    }

    fun deleteLocalProfileData() {
        viewModelScope.launch {
            profileDao.deleteProfileData()
            val freshGuestProfile = UserProfile(
                name = "Learner",
                username = "learner",
                email = "guest@englishmastery.app",
                xp = 0,
                level = 1,
                streakDays = 0,
                todayWordsLearned = 0,
                totalWordsLearned = 0,
                totalWordsMastered = 0,
                weeklyScore = 0
            )
            profileDao.insertProfile(freshGuestProfile)
            _uiState.update {
                it.copy(
                    userProfile = freshGuestProfile,
                    activeModal = ActiveModal.NONE,
                    toastMessage = "🗑️ Local profile data deleted"
                )
            }
        }
    }

    private fun updateLeaderboardForCountry(country: String, countryFlag: String, name: String, avatar: String) {
        _uiState.update { state ->
            val updatedGlobal = state.globalLeaderboard.map { user ->
                if (user.isCurrentUser) {
                    user.copy(name = "$name (You)", country = country, countryFlag = countryFlag, avatarEmoji = avatar)
                } else user
            }
            state.copy(globalLeaderboard = updatedGlobal)
        }
    }

    fun setAudioSpeed(speed: Float) {
        audioService.setSpeed(speed)
    }

    fun toggleAppLanguage() {
        val current = _uiState.value.userProfile.appLanguage
        val next = if (current == "EN") "KM" else "EN"
        _uiState.update { it.copy(userProfile = it.userProfile.copy(appLanguage = next)) }
        viewModelScope.launch {
            profileDao.setAppLanguage(next)
        }
    }

    fun setPreferredAccent(accent: String) {
        val safeAccent = if (accent.uppercase() == "UK") "UK" else "US"
        _uiState.update { it.copy(userProfile = it.userProfile.copy(preferredAccent = safeAccent)) }
        viewModelScope.launch {
            profileDao.setPreferredAccent(safeAccent)
        }
    }

    fun togglePreferredAccent() {
        val current = _uiState.value.userProfile.preferredAccent
        val next = if (current == "US") "UK" else "US"
        setPreferredAccent(next)
    }

    fun playWordAudio(text: String, accent: String = _uiState.value.userProfile.preferredAccent) {
        if (text.isBlank()) {
            _uiState.update { 
                it.copy(toastMessage = if (it.userProfile.appLanguage == "KM") "មិនមានសំឡេងទេ" else "Audio unavailable") 
            }
            return
        }
        when (accent.uppercase()) {
            "UK" -> playUk(text)
            "KH" -> playKhmer(text)
            else -> playUs(text)
        }
    }

    fun markWordMastered(word: VocabularyEntity) {
        viewModelScope.launch {
            val isAlreadyMastered = word.status == "MASTERED" || vocabDao.getWordById(word.id)?.status == "MASTERED"
            if (isAlreadyMastered) {
                _uiState.update {
                    it.copy(toastMessage = if (it.userProfile.appLanguage == "KM") "ពាក្យនេះបានចេះរួចរាល់ហើយ" else "Already mastered")
                }
                return@launch
            }

            val now = System.currentTimeMillis()
            val nextReview = now + (60 * 24 * 60 * 60 * 1000L) // 60 days
            vocabDao.markCorrect(word.id, "MASTERED", 5, nextReview, now)
            profileDao.addXp(10)
            profileDao.incrementWordsLearned()

            val updatedWord = word.copy(status = "MASTERED", srsLevel = 5, lastPracticedTimestamp = now, nextReviewTimestamp = nextReview)
            _uiState.update { state ->
                val updatedList = state.vocabularyList.map { if (it.id == word.id) updatedWord else it }
                val updatedFiltered = state.filteredVocabularyList.map { if (it.id == word.id) updatedWord else it }
                state.copy(
                    selectedWord = updatedWord,
                    vocabularyList = updatedList,
                    filteredVocabularyList = updatedFiltered,
                    toastMessage = if (state.userProfile.appLanguage == "KM") "🎉 ពាក្យបានចេះស្ទាត់! +10 XP" else "🎉 Word mastered! +10 XP"
                )
            }
        }
    }

    fun showToast(message: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(toastMessage = message) }
            delay(2500)
            _uiState.update { if (it.toastMessage == message) it.copy(toastMessage = null) else it }
        }
    }

    fun selectNextWord() {
        val state = _uiState.value
        val list = if (state.filteredVocabularyList.isNotEmpty()) state.filteredVocabularyList else state.vocabularyList
        if (list.isEmpty()) return

        val currentWord = state.selectedWord
        val currentIndex = list.indexOfFirst { it.id == currentWord?.id }
        val nextIndex = if (currentIndex >= 0 && currentIndex + 1 < list.size) {
            currentIndex + 1
        } else {
            0
        }
        val nextWord = list[nextIndex]
        _uiState.update {
            it.copy(
                selectedWord = nextWord,
                activeModal = ActiveModal.WORD_DETAIL,
                toastMessage = if (it.userProfile.appLanguage == "KM") "📚 ពាក្យបន្ទាប់: ${nextWord.word}" else "📚 Next word: ${nextWord.word}"
            )
        }
    }

    fun openAiTutorForWord(word: String, prompt: String? = null) {
        val actualPrompt = prompt ?: "Explain the word \"$word\" in detail with CEFR level, Khmer translation, and C1 academic sentence."
        _uiState.update { it.copy(activeModal = ActiveModal.AI_TUTOR) }
        sendTutorMessage(actualPrompt, word)
    }

    fun closeAiTutor() {
        // If there's an active selectedWord, return to Word Detail, otherwise close
        _uiState.update { state ->
            if (state.selectedWord != null) {
                state.copy(activeModal = ActiveModal.WORD_DETAIL)
            } else {
                state.copy(activeModal = ActiveModal.NONE)
            }
        }
    }

    // Dynamic Vocabulary Batch Loader (Strict hard limit of 20,481)
    fun importNextVocabularyBatch() {
        viewModelScope.launch {
            val currentCount = vocabDao.getTotalCount()
            val maxCap = PreloadedVocabularyData.MAX_VOCABULARY_WORDS
            
            if (currentCount >= maxCap) {
                _uiState.update { 
                    it.copy(
                        isImportingBatch = false, 
                        importProgressMessage = "Vocabulary database is full (20,481 / 20,481 words)"
                    ) 
                }
                return@launch
            }

            val remainingSlots = maxCap - currentCount
            val importCount = minOf(1000, remainingSlots)

            _uiState.update { 
                it.copy(
                    isImportingBatch = true, 
                    importProgressMessage = "Syncing up to $importCount unique real vocabulary entries..."
                ) 
            }

            val existingWords = vocabDao.getAllWordsRaw().map { it.lowercase().trim().replace(Regex("\\s+"), " ") }.toSet()
            val batch = withContext(Dispatchers.Default) {
                PreloadedVocabularyData.getImportableVocabularyBatch(existingWords, importCount)
            }

            val insertedCount = if (batch.isNotEmpty()) {
                vocabDao.safeInsertUniqueWords(batch, maxCap)
            } else {
                0
            }

            delay(300)
            val updatedCount = vocabDao.getTotalCount()
            _uiState.update { 
                it.copy(
                    isImportingBatch = false, 
                    importProgressMessage = if (updatedCount >= maxCap) {
                        "Vocabulary database is full (20,481 / 20,481 words)"
                    } else if (insertedCount > 0) {
                        "Successfully imported $insertedCount unique words!"
                    } else {
                        "No additional unique words to import."
                    }
                ) 
            }
        }
    }

    // SRS Learning Action
    fun markWordLearned(word: VocabularyEntity, isCorrect: Boolean) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            if (isCorrect) {
                val nextLevel = (word.srsLevel + 1).coerceAtMost(5)
                val intervals = listOf(1, 3, 7, 14, 30, 60)
                val intervalDays = intervals.getOrElse(nextLevel) { 30 }
                val nextReview = now + (intervalDays * 24 * 60 * 60 * 1000L)
                val status = if (nextLevel >= 4) "MASTERED" else "LEARNING"
                vocabDao.markCorrect(word.id, status, nextLevel, nextReview, now)
                profileDao.addXp(10)
                profileDao.incrementWordsLearned()
            } else {
                val nextReview = now + (1 * 24 * 60 * 60 * 1000L) // review tomorrow
                vocabDao.markIncorrect(word.id, nextReview, now)
            }
        }
    }

    // Quiz Arena
    fun startQuiz(type: QuizType? = null) {
        viewModelScope.launch {
            val words = vocabDao.getRandomWords(5)
            if (words.isNotEmpty()) {
                val questions = words.mapIndexed { idx, w ->
                    val qType = type ?: QuizType.values()[idx % QuizType.values().size]
                    createQuizQuestion(w, qType, words)
                }
                _uiState.update {
                    it.copy(
                        currentQuizQuestions = questions,
                        currentQuizIndex = 0,
                        quizScore = 0,
                        quizSelectedOption = null,
                        isQuizAnswerSubmitted = false,
                        quizSpellingInput = "",
                        isQuizFinished = false,
                        quizEarnedXp = 0,
                        activeModal = ActiveModal.QUIZ
                    )
                }
            }
        }
    }

    private fun createQuizQuestion(target: VocabularyEntity, type: QuizType, allSample: List<VocabularyEntity>): QuizQuestion {
        val otherWords = allSample.filter { it.id != target.id }.shuffled()
        val dummy1 = otherWords.getOrNull(0)?.khmer ?: "សម្រួល"
        val dummy2 = otherWords.getOrNull(1)?.khmer ?: "គាំទ្រ"
        val dummy3 = otherWords.getOrNull(2)?.khmer ?: "ឱកាស"

        return when (type) {
            QuizType.ENGLISH_TO_KHMER -> {
                val options = listOf(target.khmer, dummy1, dummy2, dummy3).shuffled()
                QuizQuestion(
                    id = "q_${target.id}",
                    type = type,
                    wordId = target.id,
                    prompt = "What is the Khmer translation of \"${target.word}\"?",
                    promptKhmer = "តើពាក្យ \"${target.word}\" មានន័យជាភាសាខ្មែរថាយ៉ាងណា?",
                    targetWord = target.word,
                    targetKhmer = target.khmer,
                    options = options,
                    correctIndex = options.indexOf(target.khmer),
                    explanation = "${target.word} (${target.cefr}) = ${target.khmer}. ${target.simpleMeaning}",
                    explanationKhmer = "ពាក្យ ${target.word} ប្រែថា ${target.khmer}។ ${target.khmerExplanation}",
                    cefr = target.cefr
                )
            }
            QuizType.KHMER_TO_ENGLISH -> {
                val optWords = (listOf(target.word) + otherWords.take(3).map { it.word }).shuffled()
                QuizQuestion(
                    id = "q_${target.id}",
                    type = type,
                    wordId = target.id,
                    prompt = "Choose the correct English word for: \"${target.khmer}\"",
                    promptKhmer = "ជ្រើសរើសពាក្យអង់គ្លេសត្រឹមត្រូវសម្រាប់: \"${target.khmer}\"",
                    targetWord = target.word,
                    targetKhmer = target.khmer,
                    options = optWords,
                    correctIndex = optWords.indexOf(target.word),
                    explanation = "${target.word} = ${target.khmer}",
                    explanationKhmer = "${target.word} មានន័យថា ${target.khmer}",
                    cefr = target.cefr
                )
            }
            QuizType.LISTENING -> {
                val optWords = (listOf(target.word) + otherWords.take(3).map { it.word }).shuffled()
                QuizQuestion(
                    id = "q_${target.id}",
                    type = type,
                    wordId = target.id,
                    prompt = "🔊 Listen to the pronunciation and select the correct word:",
                    promptKhmer = "🔊 ស្តាប់ការបញ្ចេញសំឡេង រួចជ្រើសរើសពាក្យដែលត្រឹមត្រូវ:",
                    targetWord = target.word,
                    targetKhmer = target.khmer,
                    audioText = target.word,
                    accent = "US",
                    options = optWords,
                    correctIndex = optWords.indexOf(target.word),
                    explanation = "The audio pronounced: ${target.word} (${target.ipaUs})",
                    explanationKhmer = "សំឡេងបញ្ចេញថា: ${target.word} (${target.khmer})",
                    cefr = target.cefr
                )
            }
            QuizType.FILL_IN_THE_BLANK -> {
                val sentenceWithBlank = target.simpleExample.replace(target.word, "_______", ignoreCase = true)
                val optWords = (listOf(target.word) + otherWords.take(3).map { it.word }).shuffled()
                QuizQuestion(
                    id = "q_${target.id}",
                    type = type,
                    wordId = target.id,
                    prompt = "Fill in the blank:\n\"$sentenceWithBlank\"",
                    promptKhmer = "បំពេញចន្លោះប្រហោងក្នុងប្រយោគ:\n\"$sentenceWithBlank\"",
                    targetWord = target.word,
                    targetKhmer = target.khmer,
                    options = optWords,
                    correctIndex = optWords.indexOf(target.word),
                    explanation = target.simpleExample,
                    explanationKhmer = target.khmerExample,
                    cefr = target.cefr
                )
            }
            QuizType.SPELLING -> {
                QuizQuestion(
                    id = "q_${target.id}",
                    type = type,
                    wordId = target.id,
                    prompt = "Listen to the word and type its exact spelling:",
                    promptKhmer = "ស្តាប់ពាក្យ រួចវាយអក្ខរាវិរុទ្ធ (Spelling) ឱ្យបានត្រឹមត្រូវ:",
                    targetWord = target.word,
                    targetKhmer = target.khmer,
                    audioText = target.word,
                    options = emptyList(),
                    correctIndex = 0,
                    explanation = "Correct spelling is: ${target.word}",
                    explanationKhmer = "អក្ខរាវិរុទ្ធត្រឹមត្រូវគឺ: ${target.word}",
                    cefr = target.cefr
                )
            }
            else -> {
                val optMeanings = (listOf(target.simpleMeaning) + otherWords.take(3).map { it.simpleMeaning }).shuffled()
                QuizQuestion(
                    id = "q_${target.id}",
                    type = QuizType.MULTIPLE_CHOICE,
                    wordId = target.id,
                    prompt = "What is the meaning of \"${target.word}\"?",
                    promptKhmer = "តើពាក្យ \"${target.word}\" មានអត្ថន័យដូចម្តេច?",
                    targetWord = target.word,
                    targetKhmer = target.khmer,
                    options = optMeanings,
                    correctIndex = optMeanings.indexOf(target.simpleMeaning),
                    explanation = "${target.word}: ${target.simpleMeaning} (${target.khmer})",
                    explanationKhmer = "${target.word}: ${target.khmerExplanation}",
                    cefr = target.cefr
                )
            }
        }
    }

    fun submitQuizAnswer(selectedIndex: Int?) {
        val state = _uiState.value
        val currentQ = state.currentQuizQuestions.getOrNull(state.currentQuizIndex) ?: return
        if (state.isQuizAnswerSubmitted) return

        val isCorrect = if (currentQ.type == QuizType.SPELLING) {
            state.quizSpellingInput.trim().equals(currentQ.targetWord.trim(), ignoreCase = true)
        } else {
            selectedIndex == currentQ.correctIndex
        }

        val earnedXp = if (isCorrect) 15 else 0

        viewModelScope.launch {
            val word = vocabDao.getWordById(currentQ.wordId)
            if (word != null) {
                markWordLearned(word, isCorrect)
            }
            profileDao.incrementQuestionsDone()
            if (isCorrect) {
                profileDao.addXp(earnedXp)
            }
        }

        _uiState.update {
            it.copy(
                quizSelectedOption = selectedIndex,
                isQuizAnswerSubmitted = true,
                quizScore = if (isCorrect) it.quizScore + 1 else it.quizScore,
                quizEarnedXp = it.quizEarnedXp + earnedXp
            )
        }
    }

    fun setQuizSpellingInput(input: String) {
        _uiState.update { it.copy(quizSpellingInput = input) }
    }

    fun nextQuizQuestion() {
        val state = _uiState.value
        if (state.currentQuizIndex + 1 < state.currentQuizQuestions.size) {
            _uiState.update {
                it.copy(
                    currentQuizIndex = it.currentQuizIndex + 1,
                    quizSelectedOption = null,
                    isQuizAnswerSubmitted = false,
                    quizSpellingInput = ""
                )
            }
        } else {
            _uiState.update { it.copy(isQuizFinished = true) }
        }
    }

    // Daily Mission
    fun claimDailyMission() {
        openDailyMissionCompleteModal()
    }

    fun openDailyMissionCompleteModal() {
        _uiState.update {
            it.copy(
                dailyMissionCompleteModal = true,
                celebrationMessage = "🎉 DAILY MISSION COMPLETE!",
                celebrationXp = 150,
                activeModal = ActiveModal.DAILY_MISSION_COMPLETE,
                isContinuingLearning = false
            )
        }
        viewModelScope.launch {
            val currentProfile = _uiState.value.userProfile
            val isAlreadyClaimed = currentProfile.missionClaimed
            
            // Award XP once and save in DB
            if (!isAlreadyClaimed) {
                profileDao.claimDailyMissionWithXp(150)
                val updatedProfile = profileDao.getUserProfile()
                if (updatedProfile != null) {
                    _uiState.update { it.copy(userProfile = updatedProfile) }
                }
            }
        }
    }

    fun dismissDailyMissionModal() {
        _uiState.update {
            it.copy(
                dailyMissionCompleteModal = false,
                celebrationMessage = null,
                isContinuingLearning = false,
                activeModal = if (it.activeModal == ActiveModal.DAILY_MISSION_COMPLETE) ActiveModal.NONE else it.activeModal
            )
        }
    }

    fun onContinueLearning() {
        if (_uiState.value.isContinuingLearning) return
        // Immediately dismiss modal on UI thread
        _uiState.update {
            it.copy(
                dailyMissionCompleteModal = false,
                celebrationMessage = null,
                isContinuingLearning = true,
                activeModal = ActiveModal.NONE
            )
        }

        viewModelScope.launch {
            try {
                // Ensure mission is marked claimed in DB
                profileDao.claimDailyMissionWithXp(150)
                val profile = profileDao.getUserProfile()
                if (profile != null) {
                    _uiState.update { it.copy(userProfile = profile) }
                }

                // Check unfinished vocabulary
                val unmasteredWords = vocabDao.getUnmasteredWords(5)
                val todayLearned = _uiState.value.userProfile.todayWordsLearned
                val dailyGoal = _uiState.value.userProfile.dailyGoalWords

                _uiState.update { it.copy(isContinuingLearning = false) }

                // Route to appropriate next learning activity
                if (unmasteredWords.isNotEmpty() && todayLearned < dailyGoal) {
                    // Unfinished vocabulary lessons: go directly to 📚 NEXT VOCABULARY
                    val nextWord = unmasteredWords.first()
                    _uiState.update {
                        it.copy(
                            currentTab = NavigationTab.LEARN,
                            selectedWord = nextWord,
                            activeModal = ActiveModal.WORD_DETAIL,
                            toastMessage = "📚 Next Word: ${nextWord.word}"
                        )
                    }
                } else if (todayLearned >= dailyGoal) {
                    // Today's vocabulary is complete: go to 🎯 NEXT CHALLENGE
                    _uiState.update {
                        it.copy(
                            currentTab = NavigationTab.CHALLENGE,
                            activeModal = ActiveModal.NONE,
                            toastMessage = "🎯 Next Challenge Ready!"
                        )
                    }
                } else {
                    // All daily activities complete: return to 🏠 HOME
                    _uiState.update {
                        it.copy(
                            currentTab = NavigationTab.HOME,
                            activeModal = ActiveModal.NONE,
                            toastMessage = "🎉 Daily goal completed!"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        dailyMissionCompleteModal = false,
                        celebrationMessage = null,
                        isContinuingLearning = false,
                        activeModal = ActiveModal.NONE
                    )
                }
            }
        }
    }

    fun clearToastMessage() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    // Placement Test
    fun startPlacementTest() {
        val questions = listOf(
            PlacementQuestion(1, "A1", "I _______ a student in Phnom Penh.", "ខ្ញុំ _______ ជានិស្សិតនៅភ្នំពេញ។", listOf("am", "is", "are", "be"), 0, "Use 'am' with 'I'."),
            PlacementQuestion(2, "A2", "Yesterday, we _______ to the library to study English.", "កាលពីម្សិលមិញ ពួកយើង _______ ទៅបណ្ណាល័យដើម្បីរៀនភាសាអង់គ្លេស។", listOf("go", "went", "going", "gone"), 1, "Past simple of 'go' is 'went'."),
            PlacementQuestion(3, "B1", "If I receive the scholarship, I _______ my master's degree in Australia.", "ប្រសិនបើខ្ញុំទទួលបានអាហារូបករណ៍ ខ្ញុំ _______ ថ្នាក់អនុបណ្ឌិតនៅអូស្ត្រាលី។", listOf("pursue", "will pursue", "pursued", "pursuing"), 1, "First conditional: If + present, will + verb."),
            PlacementQuestion(4, "B2", "The organization aims to _______ educational resources to rural areas.", "អង្គការនេះមានគោលបំណង _______ ធនធានអប់រំទៅកាន់តំបន់ជនបទ។", listOf("allocate", "hesitate", "aggravate", "deteriorate"), 0, "'Allocate' means distribute resources."),
            PlacementQuestion(5, "C1", "The empirical findings _______ the initial hypothesis regarding climate resilience.", "ការរកឃើញបែបពិសោធន៍ _______ សម្មតិកម្មដំបូងស្តីពីភាពធន់នៃអាកាសធាតុ។", listOf("corroborated", "contradicted superficially", "evaporated", "undermined completely"), 0, "'Corroborate' means to confirm or support with evidence."),
            PlacementQuestion(6, "C2", "The professor delivered a _______ exposition that demystified quantum economics.", "សាស្ត្រាចារ្យបានធ្វើបទបង្ហាញយ៉ាង _______ ដែលបានបំភ្លឺអំពីសេដ្ឋកិច្ចកង់ទិច។", listOf("lucid", "opaque", "superficial", "convoluted"), 0, "'Lucid' means expressed clearly and easy to understand.")
        )
        _uiState.update {
            it.copy(
                placementQuestions = questions,
                placementIndex = 0,
                placementAnswers = mutableListOf(),
                isPlacementFinished = false,
                activeModal = ActiveModal.PLACEMENT_TEST
            )
        }
    }

    fun submitPlacementAnswer(choiceIdx: Int) {
        val state = _uiState.value
        val answers = state.placementAnswers.toMutableList()
        answers.add(choiceIdx)

        if (state.placementIndex + 1 < state.placementQuestions.size) {
            _uiState.update {
                it.copy(
                    placementIndex = it.placementIndex + 1,
                    placementAnswers = answers
                )
            }
        } else {
            // Calculate placement
            var correct = 0
            state.placementQuestions.forEachIndexed { i, q ->
                if (answers.getOrNull(i) == q.correctIndex) correct++
            }
            val level = when (correct) {
                0, 1 -> "A1"
                2 -> "A2"
                3 -> "B1"
                4 -> "B2"
                5 -> "C1"
                else -> "C2"
            }
            _uiState.update {
                it.copy(
                    placementAnswers = answers,
                    isPlacementFinished = true,
                    estimatedPlacementLevel = level
                )
            }
            viewModelScope.launch {
                val updated = state.userProfile.copy(currentCefr = level, isOnboarded = true)
                profileDao.updateProfile(updated)
            }
        }
    }

    // AI English Tutor
    fun sendTutorMessage(text: String, contextWord: String? = null) {
        if (text.isBlank()) return
        val currentMessages = _uiState.value.tutorMessages.toMutableList()
        currentMessages.add(Pair(true, text))

        _uiState.update {
            it.copy(
                tutorMessages = currentMessages,
                tutorInputText = "",
                isTutorLoading = true
            )
        }

        viewModelScope.launch {
            val aiResponse = geminiService.askTutor(text, contextWord)
            val updated = _uiState.value.tutorMessages.toMutableList()
            updated.add(Pair(false, aiResponse))
            _uiState.update {
                it.copy(
                    tutorMessages = updated,
                    isTutorLoading = false
                )
            }
        }
    }

    fun setTutorInput(text: String) {
        _uiState.update { it.copy(tutorInputText = text) }
    }

    // Scholarship Interview Simulator
    fun selectInterviewQuestion(index: Int) {
        _uiState.update {
            it.copy(
                currentInterviewIndex = index,
                interviewAnswerText = "",
                interviewFeedback = null
            )
        }
    }

    fun setInterviewAnswer(text: String) {
        _uiState.update { it.copy(interviewAnswerText = text) }
    }

    fun evaluateInterviewAnswer() {
        val state = _uiState.value
        val q = state.interviewQuestions.getOrNull(state.currentInterviewIndex) ?: return
        if (state.interviewAnswerText.isBlank()) return

        _uiState.update { it.copy(isEvaluatingInterview = true) }

        viewModelScope.launch {
            val feedback = geminiService.evaluateScholarshipInterviewAnswer(q.question, state.interviewAnswerText)
            _uiState.update {
                it.copy(
                    interviewFeedback = feedback,
                    isEvaluatingInterview = false
                )
            }
            profileDao.addXp(50)
            profileDao.completeSentenceChallenge()
        }
    }

    // Pronunciation Practice
    fun startPronunciationPractice(word: VocabularyEntity) {
        _uiState.update {
            it.copy(
                practiceTargetWord = word,
                isRecording = false,
                recordedAudioFeedback = null,
                pronunciationScore = null,
                activeModal = ActiveModal.PRONUNCIATION_PRACTICE
            )
        }
    }

    fun recordPronunciationMock() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRecording = true, recordedAudioFeedback = null) }
            delay(2000)
            val score = (88..98).random()
            _uiState.update {
                it.copy(
                    isRecording = false,
                    pronunciationScore = score,
                    recordedAudioFeedback = "🎯 Excellent clarity ($score%)! Native stress on syllable 2 matched. Intonation curve: 95% accurate."
                )
            }
            profileDao.incrementPronunciationsDone()
            profileDao.addXp(20)
        }
    }

    fun selectCertificate(cert: Certificate) {
        _uiState.update { it.copy(selectedCertificate = cert, activeModal = ActiveModal.CERTIFICATE_VIEW) }
    }

    private fun startQuoteRotation() {
        viewModelScope.launch {
            var index = 0
            while (true) {
                delay(12000) // Rotate quote every 12 seconds
                index = (index + 1) % quotesList.size
                _uiState.update { it.copy(currentQuote = quotesList[index]) }
            }
        }
    }

    private fun setupBadgesAndCertificates() {
        val badges = listOf(
            Badge("b_first_day", "First Day", "ថ្ងៃដំបូង", "Started the English Mastery journey", "បានចាប់ផ្តើមដំណើររៀនសូត្រភាសាអង់គ្លេស", "🌟", "STREAK", true, "2026-08-15", "Complete 1st day"),
            Badge("b_streak_7", "7-Day Streak", "៧ ថ្ងៃជាប់គ្នា", "Maintained learning for 7 consecutive days", "រៀនជាប់គ្នាបាន ៧ ថ្ងៃឥតដាច់", "🔥", "STREAK", true, "2026-08-22", "7-day streak"),
            Badge("b_streak_30", "30-Day Streak", "៣០ ថ្ងៃជាប់គ្នា", "One month of unbroken dedication", "ការតាំងចិត្តរៀន ១ ខែពេញ", "🔥", "STREAK", false, "", "30-day streak"),
            Badge("b_words_100", "100 Words", "១០០ ពាក្យ", "Mastered 100 essential English words", "ចេះចាំស្ទាត់ ១០០ ពាក្យដំបូង", "📚", "WORDS", false, "", "Learn 100 words"),
            Badge("b_words_1000", "1,000 Words", "១,០០០ ពាក្យ", "Built a powerful 1,000-word vocabulary", "កសាងឃ្លាំងវាក្យសព្ទ ១,០០០ ពាក្យ", "📚", "WORDS", false, "", "Learn 1,000 words"),
            Badge("b_words_20481", "20,481 Words Master", "មហាវាក្យសព្ទ ២០,៤៨១ ពាក្យ", "Mastered the complete 20,481 global vocabulary database", "ចេះចប់សព្វគ្រប់ឃ្លាំងវាក្យសព្ទ ២០,៤៨១ ពាក្យ", "🏆", "WORDS", false, "", "20,481 words"),
            Badge("b_a1_explorer", "A1 Explorer", "អ្នករុករក A1", "Completed CEFR A1 Beginner level", "បញ្ចប់កម្រិតដំបូង A1", "🟢", "CEFR", true, "2026-08-16", "Complete A1"),
            Badge("b_a2_achiever", "A2 Achiever", "ជ័យលាភី A2", "Completed CEFR A2 Elementary level", "បញ្ចប់កម្រិត A2", "🟢", "CEFR", true, "2026-08-19", "Complete A2"),
            Badge("b_b1_builder", "B1 Builder", "ស្ថាបនិក B1", "Completed CEFR B1 Intermediate level", "បញ្ចប់កម្រិត B1", "🔵", "CEFR", false, "", "Complete B1"),
            Badge("b_b2_champion", "B2 Champion", "ជើងឯក B2", "Completed CEFR B2 Upper Intermediate", "បញ្ចប់កម្រិត B2", "🔵", "CEFR", false, "", "Complete B2"),
            Badge("b_c1_master", "C1 Advanced Master", "មេវិជ្ជា C1", "Completed CEFR C1 Advanced level", "បញ្ចប់កម្រិតជាន់ខ្ពស់ C1", "🟣", "CEFR", false, "", "Complete C1"),
            Badge("b_c2_master", "C2 Vocabulary Master", "កំពូលមេវិជ្ជា C2", "Completed CEFR C2 Proficient level", "បញ្ចប់កម្រិតកំពូល C2", "🟣", "CEFR", false, "", "Complete C2"),
            Badge("b_scholarship_ready", "Scholarship Ready", "ត្រៀមអាហារូបករណ៍រួចរាល់", "Completed Scholarship English Mode", "បញ្ចប់វគ្គភាសាអង់គ្លេសសម្រាប់អាហារូបករណ៍", "🎓", "SPECIAL", true, "2026-08-20", "Complete Scholarship module"),
            Badge("b_ielts_challenger", "IELTS Challenger", "បេក្ខជន IELTS", "Achieved Band 7.5+ Practice Score", "ទទួលបានពិន្ទុហាត់សម Band 7.5+", "📝", "SPECIAL", true, "2026-08-21", "Score 7.5+ in IELTS practice"),
            Badge("b_global_champion", "Global Champion", "ជើងឯកពិភពលោក", "Ranked Top 20 on Global Leaderboard", "ជាប់ចំណាត់ថ្នាក់ Top 20 លើតារាងពិភពលោក", "🌍", "SPECIAL", true, "2026-08-22", "Top 20 global rank")
        )

        val certificates = listOf(
            Certificate("cert_a1", "EM-A1-89324", "Romchong Theam", "CEFR A1 Beginner Achievement", "វិញ្ញាបនបត្រសមិទ្ធផលកម្រិត A1", "A1", 450, 96, "2026-08-16", isUnlocked = true),
            Certificate("cert_a2", "EM-A2-94211", "Romchong Theam", "CEFR A2 Elementary Achievement", "វិញ្ញាបនបត្រសមិទ្ធផលកម្រិត A2", "A2", 820, 94, "2026-08-19", isUnlocked = true),
            Certificate("cert_b1", "EM-B1-Pending", "Romchong Theam", "CEFR B1 Intermediate Learning", "វិញ្ញាបនបត្រសមិទ្ធផលកម្រិត B1", "B1", 1250, 92, "In Progress", isUnlocked = false),
            Certificate("cert_scholarship", "EM-SCH-77301", "Romchong Theam", "International Scholarship English Mastery", "វិញ្ញាបនបត្រភាសាអង់គ្លេសសម្រាប់អាហារូបករណ៍អន្តរជាតិ", "SCHOLARSHIP", 350, 98, "2026-08-20", isUnlocked = true),
            Certificate("cert_ielts", "EM-IELTS-44120", "Romchong Theam", "IELTS Academic Vocabulary Achievement", "វិញ្ញាបនបត្រវាក្យសព្ទសិក្សា IELTS", "IELTS", 600, 95, "2026-08-21", isUnlocked = true)
        )

        _uiState.update { it.copy(badges = badges, certificates = certificates) }
    }

    private fun setupLeaderboards() {
        val global = listOf(
            LeaderboardUser(1, "Alex Morgan", "United States", "🇺🇸", "👨‍🎓", 42, 18920, 24500),
            LeaderboardUser(2, "James Sterling", "United Kingdom", "🇬🇧", "🧑‍💼", 39, 16800, 21900),
            LeaderboardUser(3, "Dara Chan", "Cambodia", "🇰🇭", "👨‍💻", 38, 15400, 19800),
            LeaderboardUser(4, "Aiman Rahman", "Malaysia", "🇲🇾", "🧑‍🔬", 35, 14200, 18100),
            LeaderboardUser(5, "Yuki Tanaka", "Japan", "🇯🇵", "👩‍🎨", 33, 13600, 17200),
            LeaderboardUser(6, "Nguyen Thi Minh", "Vietnam", "🇻🇳", "👩‍⚕️", 31, 12900, 16400),
            LeaderboardUser(7, "Liam O'Connor", "Australia", "🇦🇺", "🧑‍🚀", 30, 12200, 15300),
            LeaderboardUser(8, "Somchai Prasert", "Thailand", "🇹🇭", "👨‍🏫", 29, 11800, 14800),
            LeaderboardUser(9, "Min-Jun Kim", "South Korea", "🇰🇷", "🧑‍💻", 28, 11100, 14200),
            LeaderboardUser(10, "Chloe Dubois", "Canada", "🇨🇦", "👩‍🎓", 27, 10500, 13700),
            LeaderboardUser(14, "Romchong Theam (You)", "Cambodia", "🇰🇭", "🌟", 24, 8420, 12450, isCurrentUser = true)
        )

        val countries = listOf(
            CountryLeaderboard(1, "United States", "🇺🇸", 4520, 18500000L, 24500),
            CountryLeaderboard(2, "United Kingdom", "🇬🇧", 3890, 15200000L, 21900),
            CountryLeaderboard(3, "Cambodia", "🇰🇭", 6450, 14800000L, 19800),
            CountryLeaderboard(4, "Malaysia", "🇲🇾", 2980, 11400000L, 18100),
            CountryLeaderboard(5, "Japan", "🇯🇵", 3120, 10900000L, 17200),
            CountryLeaderboard(6, "Vietnam", "🇻🇳", 4890, 10200000L, 16400),
            CountryLeaderboard(7, "Australia", "🇦🇺", 2100, 9500000L, 15300),
            CountryLeaderboard(8, "Thailand", "🇹🇭", 3300, 8900000L, 14800),
            CountryLeaderboard(9, "South Korea", "🇰🇷", 2750, 8100000L, 14200),
            CountryLeaderboard(10, "Canada", "🇨🇦", 1950, 7800000L, 13700)
        )

        val friends = listOf(
            FriendItem("f1", "Sophea Rath", "👩‍🎓", "🇰🇭", 26, 9200, 12, "Studying C1 Academic"),
            FriendItem("f2", "Vannak Meas", "👨‍💻", "🇰🇭", 21, 7450, 8, "In IELTS Mock Test"),
            FriendItem("f3", "Sarah Jenkins", "👩‍🔬", "🇺🇸", 29, 11400, 15, "Online"),
            FriendItem("f4", "Kenji Sato", "🧑‍🎨", "🇯🇵", 23, 8100, 5, "In Pronunciation Arena")
        )

        _uiState.update {
            it.copy(
                globalLeaderboard = global,
                countryLeaderboard = countries,
                friendsList = friends
            )
        }
    }

    private fun setupInterviewQuestions() {
        val questions = listOf(
            ScholarshipInterviewQuestion(
                "q_int_1",
                "Why do you want to study abroad and why did you choose this scholarship?",
                "ហេតុអ្វីបានជាអ្នកចង់ទៅសិក្សានៅបរទេស ហើយហេតុអ្វីបានជាជ្រើសរើសអាហារូបករណ៍នេះ?",
                "Motivation & Alignment",
                "Mention your long-term vision, how this scholarship bridges the gap, and specific professors or research facilities.",
                "I aspire to pursue my Master's in Sustainable Development to address water security challenges in the Mekong Basin. This prestigious scholarship provides unmatched access to state-of-the-art hydrological research labs and a vibrant global scholar network, enabling me to return to Cambodia with cutting-edge expertise.",
                listOf("aspire", "sustainable", "unmatched", "expertise", "facilitate", "socioeconomic")
            ),
            ScholarshipInterviewQuestion(
                "q_int_2",
                "Describe a leadership experience where you overcame significant adversity.",
                "រៀបរាប់ពីបទពិសោធន៍ភាពជាអ្នកដឹកនាំដែលអ្នកបានជម្នះឧបសគ្គធំៗ។",
                "Leadership & Resilience",
                "Use the STAR method (Situation, Task, Action, Result) with B2/C1 vocabulary.",
                "When our student volunteer organization faced severe budget cuts, I took the initiative to mobilize local business sponsorships and transitioned our curriculum online. Through perseverance and empathetic leadership, we not only sustained the program but expanded free literacy access to 300 additional rural students.",
                listOf("initiative", "perseverance", "mobilize", "sustained", "empathetic", "adversity")
            ),
            ScholarshipInterviewQuestion(
                "q_int_3",
                "How will your studies contribute to your home country upon your return?",
                "តើការសិក្សារបស់អ្នកនឹងរួមចំណែកដល់ប្រទេសកំណើតរបស់អ្នកយ៉ាងដូចម្តេចនៅពេលត្រឡប់មកវិញ?",
                "Community Impact & Vision",
                "Detail tangible projects, policy improvements, or educational initiatives you will spearhead.",
                "Upon completion of my degree, I plan to collaborate with the Ministry of Education to formulate nationwide STEM curriculum standards. By training local educators and establishing community innovation hubs, my objective is to empower the next generation of Cambodian tech leaders.",
                listOf("contribute to", "collaborate", "formulate", "spearhead", "empower", "tangible")
            )
        )
        _uiState.update { it.copy(interviewQuestions = questions) }
    }
}
