package com.example

import android.app.Application
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.core.app.ApplicationProvider
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.EnglishMasteryTheme
import com.example.ui.viewmodel.MasteryViewModel
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = RobolectricDeviceQualifiers.Pixel8, sdk = [34])
class GreetingScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun homeScreen_rendersSuccessfully() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = MasteryViewModel(app)

    composeTestRule.setContent {
      EnglishMasteryTheme {
        HomeScreen(
          state = viewModel.uiState.value,
          viewModel = viewModel
        )
      }
    }

    composeTestRule.onNodeWithTag("tile_daily_mission").assertExists()
    composeTestRule.onNodeWithTag("tile_global_rank").assertExists()
    composeTestRule.onNodeWithTag("tile_personal_level").assertExists()
  }
}
