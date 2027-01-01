# HSB Professor AI

## Live demo

[Open the live demo](https://haseeb0033.github.io/HSB-AI-PROFESSOR-/demo/)

Browser-only functional port of `Review.kt`'s offline deck parser, self-assessed recall and missed-card retry. Verified 2/3 recalled, then a one-card retry. No Gemini, native Android app, database or learning-efficacy claim.

An Android study companion built with Kotlin, Jetpack Compose and Room. Practice recall from your own notes without a network connection, or use Gemini for guided lessons, summaries, quizzes and study plans.

## Interface preview

![Concept mockup of the offline three-card review flow: question, reveal and review buttons, and a session summary](docs/offline-review-mockup.svg)

*Illustrative interface mockup of the documented offline workflow, not an actual emulator screenshot.*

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

Install Android Studio with Android Gradle Plugin 9.1.1 support, JDK 17 and SDK 36.1. Clone the repository, open the project root in Android Studio and sync. The checked-in wrapper pins Gradle 9.3.1. Use an emulator or device running Android 7 or later.

```sh
git clone https://github.com/haseeb0033/HSB-AI-PROFESSOR-.git
cd HSB-AI-PROFESSOR-
cp .env.example .env
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

On Windows use gradlew.bat. Leave the placeholder key for offline practice. For online features set GEMINI_API_KEY in the local .env file and rebuild. Check model availability in GeminiApiClient.kt if requests fail.

## Expected results (offline sample)

| Demo action | Expected behavior |
|---|---|
| Open Practice with notes, then try 3 biology cards offline | A three-card review session starts without a Gemini request. |
| Tap Reveal answer | The card's saved answer becomes visible. |
| Mark one of three cards Review again and the others Got it | The end-of-round summary records two self-assessed correct cards and one card to revisit. |
| Retry missed cards | The review session revisits the one missed card. |
| Paste the three custom example lines above | Three valid question/answer pairs can be reviewed. |

These are documented workflow expectations; they are not measured learning outcomes or a fresh emulator test.

## Architecture and privacy

- **Review.kt** handles parsing, grading and retry rounds independently of Android. **ReviewTest.kt** covers Unicode input, deck limits and scoring.
- **ReviewPanel.kt** displays progress and reveals each answer on demand.
- **ProfessorViewModel** coordinates lessons and study data. Room stores app data locally.
- Only use synthetic notes for demos. AI requests transmit content to Gemini. Development keys in APKs are recoverable. Move API access to an authenticated backend before distributing a keyed build.
