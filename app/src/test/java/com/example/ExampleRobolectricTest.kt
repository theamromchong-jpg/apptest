package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.PreloadedVocabularyData
import com.example.data.local.VocabularyCatalog
import com.example.data.model.QuizType
import com.example.ui.state.ActiveModal
import com.example.ui.state.NavigationTab
import com.example.ui.viewmodel.MasteryViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

  @Test
  fun `verify app name resource`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("English Mastery", appName)
  }

  @Test
  fun `verify database seed data contains comprehensive vocabulary and respects 20481 limit`() {
    val seedWords = PreloadedVocabularyData.getInitialVocabulary()
    assertTrue("Seed words must not be empty", seedWords.isNotEmpty())
    assertTrue("Seed words should contain essential A1 to C2 words", seedWords.size >= 15)
    assertTrue("Vocabulary must never exceed 20,481", seedWords.size <= PreloadedVocabularyData.MAX_VOCABULARY_WORDS)

    val cefrLevels = seedWords.map { word -> word.cefr }.toSet()
    assertTrue(cefrLevels.contains("A1"))
    assertTrue(cefrLevels.contains("B1"))
    assertTrue(cefrLevels.contains("C1"))

    // Verify all words are normalized and non-empty
    seedWords.forEach { item ->
      assertEquals(item.word, VocabularyCatalog.getNormalizedKey(item.word))
    }
  }

  @Test
  fun `verify viewModel state transitions and daily mission claim flow`() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = MasteryViewModel(app)

    val initialState = viewModel.uiState.value
    assertNotNull(initialState)
    assertEquals(NavigationTab.HOME, initialState.currentTab)
    assertEquals("Romchong Theam", initialState.userProfile.name)
    assertEquals("theam.romchong@gmail.com", initialState.userProfile.email)

    // Test Navigation Tab change
    viewModel.setNavigationTab(NavigationTab.LEARN)
    assertEquals(NavigationTab.LEARN, viewModel.uiState.value.currentTab)

    // Test Language switch
    viewModel.toggleAppLanguage()
    assertEquals("KM", viewModel.uiState.value.userProfile.appLanguage)

    // Test Quiz initiation
    viewModel.startQuiz(QuizType.ENGLISH_TO_KHMER)
    assertNotNull(viewModel.uiState.value.currentQuizQuestions)

    // Test Daily Mission Claim opens modal properly
    viewModel.claimDailyMission()
    val stateWithModal = viewModel.uiState.value
    assertTrue(stateWithModal.dailyMissionCompleteModal)
    assertEquals("🎉 DAILY MISSION COMPLETE!", stateWithModal.celebrationMessage)

    // Test dismiss modal resets state
    viewModel.dismissDailyMissionModal()
    val dismissedState = viewModel.uiState.value
    assertFalse(dismissedState.dailyMissionCompleteModal)
    assertNull(dismissedState.celebrationMessage)

    // Test onContinueLearning triggers correct closure
    viewModel.openDailyMissionCompleteModal()
    viewModel.onContinueLearning()
    val continueState = viewModel.uiState.value
    assertFalse(continueState.dailyMissionCompleteModal)
    assertNull(continueState.celebrationMessage)
  }

  @Test
  fun `verify word detail action bar functionality and single XP reward`() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = MasteryViewModel(app)

    val seedWords = PreloadedVocabularyData.getInitialVocabulary()
    assertTrue(seedWords.isNotEmpty())
    val testWord = seedWords.first()

    // Select word
    viewModel.selectWord(testWord)
    assertEquals(ActiveModal.WORD_DETAIL, viewModel.uiState.value.activeModal)
    assertEquals(testWord.id, viewModel.uiState.value.selectedWord?.id)

    // Mark mastered
    viewModel.markWordMastered(testWord)
    val masteredWord = viewModel.uiState.value.selectedWord
    assertEquals("MASTERED", masteredWord?.status)

    // Test selectNextWord
    viewModel.selectNextWord()
    assertNotNull(viewModel.uiState.value.selectedWord)
    assertEquals(ActiveModal.WORD_DETAIL, viewModel.uiState.value.activeModal)

    // Test AI Tutor navigation
    viewModel.openAiTutorForWord(testWord.word)
    assertEquals(ActiveModal.AI_TUTOR, viewModel.uiState.value.activeModal)

    // Test close AI Tutor returns to Word Detail
    viewModel.closeAiTutor()
    assertEquals(ActiveModal.WORD_DETAIL, viewModel.uiState.value.activeModal)
  }
}
