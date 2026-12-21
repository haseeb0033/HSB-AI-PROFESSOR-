# HSB Professor AI

An Android study assistant built with Kotlin, Jetpack Compose and Room. Turn sample notes into study material, quiz yourself and create a study plan with Gemini.

## Local demo

1. Install Android Studio with support for Android Gradle Plugin 9.1.1, JDK 17 and Android SDK 36.1. Use Gradle 9.3.1 locally because this checkout has no wrapper.
2. Copy `.env.example` to `.env` at the repository root. Set GEMINI_API_KEY to a restricted development key and keep that file private.
3. Open the root project, sync and run the debug variant on Android 7 or newer. Android Studio manages the debug keystore.
4. Try a short fictional lesson in the notes screen. Verify generated answers against a trusted source.

Run `gradle :app:assembleDebug :app:testDebugUnitTest` from the repository root. Check that your account supports the model configured in GeminiApiClient.kt if requests fail.

## Privacy

Prompts and notes are transmitted to Gemini. Avoid personal student data. The local build embeds the development key in the APK. Before distributing builds, move API calls and credentials to an authenticated server.
