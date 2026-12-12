package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.BatchImportDialog
import com.example.ui.components.CelebrationDialog
import com.example.ui.components.CertificateDialog
import com.example.ui.components.DailyMissionCompleteDialog
import com.example.ui.components.WordDetailSheet
import com.example.ui.components.WordProgressionDialog
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.AiTutorSheet
import com.example.ui.screens.ChallengeScreen
import com.example.ui.screens.EditProfileScreen
import com.example.ui.screens.GlobalArenaScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.PlacementTestDialog
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.PronunciationPracticeDialog
import com.example.ui.screens.QuizModal
import com.example.ui.screens.SettingsScreen
import com.example.ui.state.ActiveModal
import com.example.ui.state.NavigationTab
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EnglishMasteryTheme
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.viewmodel.MasteryViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    private val viewModel: MasteryViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EnglishMasteryTheme {
                MainAppScaffold(viewModel = viewModel)
            }
        }
    }
}

data class BottomNavItem(
    val tab: NavigationTab,
    val labelEn: String,
    val labelKm: String,
    val icon: ImageVector,
    val emoji: String,
    val tag: String
)

@Composable
fun MainAppScaffold(viewModel: MasteryViewModel) {
    val state by viewModel.uiState.collectAsState()
    val isKhmer = state.userProfile.appLanguage == "KM"

    val celebrationMsg = state.celebrationMessage
    val isDailyMissionCompleteOpen = state.dailyMissionCompleteModal ||
            state.activeModal == ActiveModal.DAILY_MISSION_COMPLETE ||
            (!celebrationMsg.isNullOrBlank())

    // Mobile back button handling
    val isAnyModalOpen = isDailyMissionCompleteOpen || state.activeModal != ActiveModal.NONE

    BackHandler(enabled = isAnyModalOpen) {
        if (isDailyMissionCompleteOpen) {
            viewModel.dismissDailyMissionModal()
        } else {
            viewModel.closeModal()
        }
    }

    // Auto-dismiss toast after 3 seconds
    LaunchedEffect(state.toastMessage) {
        if (state.toastMessage != null) {
            delay(3000)
            viewModel.clearToastMessage()
        }
    }

    val navItems = listOf(
        BottomNavItem(NavigationTab.HOME, "Home", "ទំព័រដើម", Icons.Default.Home, "🏠", "nav_home"),
        BottomNavItem(NavigationTab.LEARN, "Learn", "រៀន", Icons.Default.MenuBook, "📚", "nav_learn"),
        BottomNavItem(NavigationTab.CHALLENGE, "Arena", "ប្រកួត", Icons.Default.EmojiEvents, "🎯", "nav_challenge"),
        BottomNavItem(NavigationTab.GLOBAL, "Global", "ពិភពលោក", Icons.Default.Public, "🌍", "nav_global"),
        BottomNavItem(NavigationTab.PROFILE, "Me", "គណនី", Icons.Default.Person, "👤", "nav_profile")
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianDark)
            .statusBarsPadding()
            .navigationBarsPadding(),
        containerColor = ObsidianDark,
        bottomBar = {
            // Professional Polish Bottom Navigation Bar (#12161D with border-slate-800)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(SlateSurfaceVariant)
                    .border(1.dp, SlateBorderSubtle)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                navItems.forEach { item ->
                    val isSelected = state.currentTab == item.tab
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { viewModel.setNavigationTab(item.tab) }
                            .padding(horizontal = 10.dp, vertical = 2.dp)
                            .testTag(item.tag)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 44.dp, height = 28.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (isSelected) ElectricCyan.copy(alpha = 0.15f) else Color.Transparent),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = item.emoji,
                                fontSize = 16.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (isKhmer) item.labelKm else item.labelEn,
                            color = if (isSelected) ElectricCyan else TextTertiary,
                            fontSize = 9.5.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Main Screen Content
            when (state.currentTab) {
                NavigationTab.HOME -> HomeScreen(state = state, viewModel = viewModel)
                NavigationTab.LEARN -> LearnScreen(state = state, viewModel = viewModel)
                NavigationTab.CHALLENGE -> ChallengeScreen(state = state, viewModel = viewModel)
                NavigationTab.GLOBAL -> GlobalArenaScreen(state = state, viewModel = viewModel)
                NavigationTab.PROFILE -> ProfileScreen(state = state, viewModel = viewModel)
            }

            // Top Toast / Feedback Notification Banner
            AnimatedVisibility(
                visible = state.toastMessage != null,
                enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp, start = 20.dp, end = 20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(SlateSurface)
                        .border(1.dp, NeonEmerald, RoundedCornerShape(16.dp))
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = "Success",
                            tint = NeonEmerald,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = state.toastMessage ?: "",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Modal: Account Panel
            if (state.activeModal == ActiveModal.ACCOUNT_PANEL) {
                AccountScreen(
                    state = state,
                    viewModel = viewModel,
                    onBack = { viewModel.closeModal() }
                )
            }

            // Modal: Edit Profile Screen
            if (state.activeModal == ActiveModal.EDIT_PROFILE) {
                EditProfileScreen(
                    currentProfile = state.userProfile,
                    onSave = { viewModel.saveEditedProfile(it) },
                    onCancel = {
                        // Return to account panel if we came from account, or close modal
                        viewModel.openModal(ActiveModal.ACCOUNT_PANEL)
                    }
                )
            }

            // Modal: Settings Screen
            if (state.activeModal == ActiveModal.SETTINGS_VIEW) {
                SettingsScreen(
                    state = state,
                    viewModel = viewModel,
                    initialSection = state.activeSettingsSection,
                    onBack = {
                        viewModel.openModal(ActiveModal.ACCOUNT_PANEL)
                    }
                )
            }

            // Modal: Word Detail Bottom Sheet
            if (state.activeModal == ActiveModal.WORD_DETAIL && state.selectedWord != null) {
                WordDetailSheet(
                    word = state.selectedWord,
                    onDismiss = { viewModel.closeModal() },
                    onPlayUs = { viewModel.playUs(it) },
                    onPlayUk = { viewModel.playUk(it) },
                    onPlayKhmer = { viewModel.playKhmer(it) },
                    preferredAccent = state.userProfile.preferredAccent,
                    onSelectAccent = { viewModel.setPreferredAccent(it) },
                    audioSpeed = state.audioSpeed,
                    onSpeedChange = { viewModel.setAudioSpeed(it) },
                    onPracticePronunciation = { viewModel.startPronunciationPractice(it) },
                    onAskAiTutor = {
                        viewModel.openAiTutorForWord(it)
                    },
                    onMarkMastered = { viewModel.markWordMastered(it) },
                    onNextWord = { viewModel.selectNextWord() },
                    onShowToast = { viewModel.showToast(it) },
                    isKhmer = isKhmer
                )
            }

            // Modal: AI Tutor Sheet
            if (state.activeModal == ActiveModal.AI_TUTOR) {
                AiTutorSheet(
                    tutorMessages = state.tutorMessages,
                    tutorInputText = state.tutorInputText,
                    isTutorLoading = state.isTutorLoading,
                    onInputChange = { viewModel.setTutorInput(it) },
                    onSendMessage = { viewModel.sendTutorMessage(it, state.selectedWord?.word) },
                    interviewQuestions = state.interviewQuestions,
                    currentInterviewIndex = state.currentInterviewIndex,
                    interviewAnswerText = state.interviewAnswerText,
                    interviewFeedback = state.interviewFeedback,
                    isEvaluatingInterview = state.isEvaluatingInterview,
                    onSelectInterviewQuestion = { viewModel.selectInterviewQuestion(it) },
                    onInterviewAnswerChange = { viewModel.setInterviewAnswer(it) },
                    onEvaluateInterview = { viewModel.evaluateInterviewAnswer() },
                    onDismiss = { viewModel.closeAiTutor() },
                    isKhmer = isKhmer
                )
            }

            // Modal: Quiz Modal
            if (state.activeModal == ActiveModal.QUIZ) {
                QuizModal(
                    questions = state.currentQuizQuestions,
                    currentIndex = state.currentQuizIndex,
                    score = state.quizScore,
                    selectedOption = state.quizSelectedOption,
                    isAnswerSubmitted = state.isQuizAnswerSubmitted,
                    spellingInput = state.quizSpellingInput,
                    isQuizFinished = state.isQuizFinished,
                    earnedXp = state.quizEarnedXp,
                    onOptionSelected = { viewModel.submitQuizAnswer(it) },
                    onSpellingChange = { viewModel.setQuizSpellingInput(it) },
                    onSubmitSpelling = { viewModel.submitQuizAnswer(null) },
                    onNextQuestion = { viewModel.nextQuizQuestion() },
                    onPlayAudio = { viewModel.playUs(it) },
                    onDismiss = { viewModel.closeModal() },
                    isKhmer = isKhmer
                )
            }

            // Modal: Adaptive Placement Test
            if (state.activeModal == ActiveModal.PLACEMENT_TEST) {
                PlacementTestDialog(
                    questions = state.placementQuestions,
                    currentIndex = state.placementIndex,
                    isFinished = state.isPlacementFinished,
                    estimatedLevel = state.estimatedPlacementLevel,
                    onSubmitAnswer = { viewModel.submitPlacementAnswer(it) },
                    onDismiss = { viewModel.closeModal() },
                    isKhmer = isKhmer
                )
            }

            // Modal: Pronunciation Practice Dialog
            if (state.activeModal == ActiveModal.PRONUNCIATION_PRACTICE) {
                PronunciationPracticeDialog(
                    word = state.practiceTargetWord,
                    isRecording = state.isRecording,
                    feedback = state.recordedAudioFeedback,
                    score = state.pronunciationScore,
                    onPlayUs = { viewModel.playUs(it) },
                    onPlayUk = { viewModel.playUk(it) },
                    onRecordClick = { viewModel.recordPronunciationMock() },
                    onDismiss = { viewModel.closeModal() },
                    isKhmer = isKhmer
                )
            }

            // Modal: Word Progression Dialog
            if (state.activeModal == ActiveModal.WORD_PROGRESSION) {
                WordProgressionDialog(
                    progressionList = state.currentProgressionList,
                    onDismiss = { viewModel.closeModal() },
                    onPlayAudio = { viewModel.playUs(it) },
                    onSelectWord = { viewModel.selectWord(it) },
                    isKhmer = isKhmer
                )
            }

            // Modal: Certificate Viewer Dialog
            if (state.activeModal == ActiveModal.CERTIFICATE_VIEW) {
                CertificateDialog(
                    certificate = state.selectedCertificate,
                    onDismiss = { viewModel.closeModal() },
                    isKhmer = isKhmer
                )
            }

            // Modal: Dynamic 20,481 Batch Import Dialog
            if (state.activeModal == ActiveModal.BATCH_IMPORT_DIALOG) {
                BatchImportDialog(
                    currentCount = state.totalWordsCount,
                    targetCount = state.targetWordsCount,
                    isLoading = state.isImportingBatch,
                    progressMessage = state.importProgressMessage,
                    onImportNextBatch = { viewModel.importNextVocabularyBatch() },
                    onDismiss = { viewModel.closeModal() },
                    onNavigateLearn = {
                        viewModel.closeModal()
                        viewModel.setNavigationTab(NavigationTab.LEARN)
                    },
                    onNavigateQuiz = {
                        viewModel.closeModal()
                        viewModel.setNavigationTab(NavigationTab.CHALLENGE)
                    },
                    isKhmer = isKhmer
                )
            }

            // Modal: Daily Mission Complete Dialog
            val showDailyMissionModal = state.dailyMissionCompleteModal ||
                    state.activeModal == ActiveModal.DAILY_MISSION_COMPLETE ||
                    (!state.celebrationMessage.isNullOrBlank())

            if (showDailyMissionModal) {
                DailyMissionCompleteDialog(
                    message = state.celebrationMessage ?: "🎉 DAILY MISSION COMPLETE!",
                    earnedXp = state.celebrationXp.coerceAtLeast(150),
                    streakDays = state.userProfile.streakDays.coerceAtLeast(8),
                    badgeProgressPercent = 80,
                    badge = state.celebrationBadge,
                    isLoading = state.isContinuingLearning,
                    onContinueLearning = { viewModel.onContinueLearning() },
                    onViewProgress = {
                        viewModel.dismissDailyMissionModal()
                        viewModel.setNavigationTab(NavigationTab.PROFILE)
                    },
                    onDismiss = { viewModel.dismissDailyMissionModal() },
                    isKhmer = isKhmer
                )
            }
        }
    }
}
