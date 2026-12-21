package com.example

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.ui.screens.AcademicFormattedText
import com.example.ui.theme.MyApplicationTheme
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = RobolectricDeviceQualifiers.Pixel8, sdk = [36])
class AcademicTextTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun headingRemovesMarkdownPrefix() {
    composeTestRule.setContent { MyApplicationTheme { AcademicFormattedText("### Photosynthesis") } }

    composeTestRule.onNodeWithText("Photosynthesis").assertExists()
  }
}
