package com.example.ui.state

import com.example.data.model.Badge
import com.example.data.model.Certificate
import com.example.data.model.CountryLeaderboard
import com.example.data.model.FriendItem
import com.example.data.model.LeaderboardUser
import com.example.data.model.PlacementQuestion
import com.example.data.model.QuizQuestion
import com.example.data.model.ScholarshipInterviewQuestion
import com.example.data.model.UserProfile
import com.example.data.model.VocabularyEntity

enum class NavigationTab {
    HOME,
    LEARN,
    CHALLENGE,
    GLOBAL,
    PROFILE
}

enum class LearnSubTab {
    ALL,
    PROGRESSION,
    SRS_REVIEW,
    PRONUNCIATION,
    SCHOLARSHIP,
    IELTS,
    TOEFL,
    WEAK_WORDS
}

enum class GlobalSubTab {
    GLOBAL_RANKING,
    COUNTRY_RANKING,
    WEEKLY_ARENA,
    FRIENDS
}

enum class ActiveModal {
    NONE,
    ACCOUNT_PANEL,
    EDIT_PROFILE,
    SETTINGS_VIEW,
    WORD_DETAIL,
    WORD_PROGRESSION,
    QUIZ,
    AI_TUTOR,
    SCHOLARSHIP_INTERVIEW,
    PRONUNCIATION_PRACTICE,
    PLACEMENT_TEST,
    CERTIFICATE_VIEW,
    LEVEL_UP,
    IELTS_PRACTICE,
    TOEFL_PRACTICE,
    BATCH_IMPORT_DIALOG,
    DAILY_MISSION_COMPLETE
}

enum class SettingsSection {
    ALL,
    ACCOUNT,
    LANGUAGE,
    AUDIO,
    LEARNING,
    TARGETS,
    NOTIFICATIONS,
    PRIVACY,
    SECURITY,
    DANGER
}

data class MotivationalQuote(
    val english: String,
    val khmer: String,
    val author: String = "English Mastery"
)

data class AppUiState(
    val currentTab: NavigationTab = NavigationTab.HOME,
    val learnSubTab: LearnSubTab = LearnSubTab.ALL,
    val globalSubTab: GlobalSubTab = GlobalSubTab.GLOBAL_RANKING,
    val activeModal: ActiveModal = ActiveModal.NONE,
    val activeSettingsSection: SettingsSection = SettingsSection.ALL,
    val dailyMissionCompleteModal: Boolean = false,
    val isContinuingLearning: Boolean = false,
    val toastMessage: String? = null,
    
    // Data
    val userProfile: UserProfile = UserProfile(),
    val totalWordsCount: Int = 16,
    val targetWordsCount: Int = 20481,
    val wordOfTheDay: VocabularyEntity? = null,
    val selectedWord: VocabularyEntity? = null,
    val vocabularyList: List<VocabularyEntity> = emptyList(),
    val filteredVocabularyList: List<VocabularyEntity> = emptyList(),
    val progressionGroups: List<String> = emptyList(),
    val currentProgressionList: List<VocabularyEntity> = emptyList(),
    val srsDueList: List<VocabularyEntity> = emptyList(),
    val weakWordsList: List<VocabularyEntity> = emptyList(),
    val masteredWordsList: List<VocabularyEntity> = emptyList(),
    val badges: List<Badge> = emptyList(),
    val certificates: List<Certificate> = emptyList(),
    val selectedCertificate: Certificate? = null,
    
    // Leaderboard
    val globalLeaderboard: List<LeaderboardUser> = emptyList(),
    val countryLeaderboard: List<CountryLeaderboard> = emptyList(),
    val friendsList: List<FriendItem> = emptyList(),
    val weeklyTimeRemaining: String = "3D 14H 22M",
    
    // Search & Filter
    val searchQuery: String = "",
    val selectedCefrFilter: String? = null, // null = all, "A1", "A2", "B1", "B2", "C1", "C2"
    val selectedCategoryFilter: String? = null,
    
    // Audio State
    val audioSpeed: Float = 1.0f,
    val isAudioPlaying: Boolean = false,
    
    // Quiz State
    val currentQuizQuestions: List<QuizQuestion> = emptyList(),
    val currentQuizIndex: Int = 0,
    val quizScore: Int = 0,
    val quizSelectedOption: Int? = null,
    val isQuizAnswerSubmitted: Boolean = false,
    val quizSpellingInput: String = "",
    val isQuizFinished: Boolean = false,
    val quizEarnedXp: Int = 0,
    
    // Placement Test State
    val placementQuestions: List<PlacementQuestion> = emptyList(),
    val placementIndex: Int = 0,
    val placementAnswers: MutableList<Int> = mutableListOf(),
    val isPlacementFinished: Boolean = false,
    val estimatedPlacementLevel: String = "B1",
    
    // Scholarship Interview State
    val interviewQuestions: List<ScholarshipInterviewQuestion> = emptyList(),
    val currentInterviewIndex: Int = 0,
    val interviewAnswerText: String = "",
    val interviewFeedback: String? = null,
    val isEvaluatingInterview: Boolean = false,
    
    // AI Tutor State
    val tutorMessages: List<Pair<Boolean, String>> = emptyList(), // Boolean: true = User, false = AI
    val tutorInputText: String = "",
    val isTutorLoading: Boolean = false,
    
    // Pronunciation Practice State
    val practiceTargetWord: VocabularyEntity? = null,
    val isRecording: Boolean = false,
    val recordedAudioFeedback: String? = null,
    val pronunciationScore: Int? = null,
    
    // Motivation Quote
    val currentQuote: MotivationalQuote = MotivationalQuote(
        "Every word you learn is another step toward your international future.",
        "រាល់ពាក្យដែលអ្នករៀន គឺជាជំហានមួយទៀតឆ្ពោះទៅកាន់អនាគតអន្តរជាតិរបស់អ្នក។"
    ),
    
    // Celebration
    val celebrationMessage: String? = null,
    val celebrationXp: Int = 150,
    val celebrationBadge: Badge? = null,
    
    // Dynamic Batch Loading status
    val isImportingBatch: Boolean = false,
    val importProgressMessage: String = ""
)
