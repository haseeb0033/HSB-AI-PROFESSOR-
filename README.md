# HSB Professor AI

An Android study companion built with Kotlin, Jetpack Compose and Room. Practice recall from your own notes without a network connection, or use Gemini for guided lessons, summaries, quizzes and study plans.

## Try the offline demo

1. Open **Practice with notes** on the dashboard or select **Notes Tutor**.
2. Tap **Try 3 biology cards offline**. Think of your answer before tapping **Reveal answer**.
3. Choose **Got it** or **Review again**. At the end of the round, copy your score and missed cards or retry only those cards.
4. Restart the full deck to measure your progress. Scores are self-assessed and last for the current session.

### Make your own deck

Paste one question and answer per line. The first colon separates the two sides. The app skips incomplete pairs and keeps the first 100 unique cards.

```text
What stores genetic information?: DNA
What carries oxygen in blood?: Hemoglobin
پانی کا کیمیائی فارمولا کیا ہے؟: H₂O
```

The same review controls work with Gemini-generated cards. Copying results places the missed questions and answers on the device clipboard.

## Build and test

Install Android Studio with Android Gradle Plugin 9.1.1 support, JDK 17 and SDK 36.1. Open the project root and sync. The checked-in wrapper pins Gradle 9.3.1. Use an emulator or device running Android 7 or later.

```sh
cp .env.example .env
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

On Windows use gradlew.bat. Leave the placeholder key for offline practice. For online features set GEMINI_API_KEY in the local .env file and rebuild. Check model availability in GeminiApiClient.kt if requests fail.

## Architecture and privacy

- **Review.kt** handles parsing, grading and retry rounds independently of Android. **ReviewTest.kt** covers Unicode input, deck limits and scoring.
- **ReviewPanel.kt** displays progress and reveals each answer on demand.
- **ProfessorViewModel** coordinates lessons and study data. Room stores app data locally.
- Only use synthetic notes for demos. AI requests transmit content to Gemini. Development keys in APKs are recoverable. Move API access to an authenticated backend before distributing a keyed build.
