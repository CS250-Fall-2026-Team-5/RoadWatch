**Group 5:**

Asher Plotsky: Asher-Branch

Grant Phillips: grant/hazard-repository

Moises Cortes: Basic Ui and Search Branch

Debora Velazquez: req-8-validation branch, app’s hazard report validation and testing layer

**Group 6:**

Jordan Baugh

Leo Freije

Kolina Katoanga

Yomna Fassatoui

In order for the app to work, you must include Google Maps API keys in your GitHub secrets as well as in your local.properties file that you create.  
Add them to the local.properties in this format: 

MAPS_API_KEY = (Your Android Maps API Key)  
IOS_MAPS_API_KEY = (Your IOS Maps API Key)  
DESKTOP_API_KEY = (Your Desktop API Key)  

You can create these API keys in Google Cloud Console. Steps:
1. Create an account with a personal email.
2. Navigate to APIs & Services on the left-side menu.
3. Search for the Maps Platform API Key in the Library. Make sure to include Maps JavaScript API and Maps SDK for iOS.
4. Go to Credentials in the sidebar and copy your API key.
5. Add the API key to all three of the lines in local.properties.

For the android app to work you must have the Android plugin installed, as well as the Android API 37.0 SDK in your platform settings.

This is a Kotlin Multiplatform project targeting Android, iOS, Desktop (JVM).

* [/iosApp](./iosApp/iosApp) contains an iOS application. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### How to run the tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Desktop tests: `./gradlew :shared:jvmTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

To run a specific test, navigate to:
`shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch`

Choose a runnable test:
- AccountCreationVerificationTests.kt
- CoordinateLimitsTest.kt
- HazardRepositoryTest.kt
- PinPlacementTest.kt
- ReportSubmissionControllerTest.kt
- ReportValidator.kt
- SharedCommonTest.kt

There are two more tests under:
- shared/src/jvmTest/kotlin/edu/sdsu/cs250/team5/road_watch/storage/SqliteHazardRepositoryTest.kt
- shared/src/jvmTest/kotlin/edu/sdsu/cs250/team5/road_watch/SharedLogicDesktopTest.kt

Example test format:
`./gradlew :shared:jvmTest --tests "edu.sdsu.cs250.team5.road_watch.[testname]"`

Note: don't include .kt at the end of the testname.

## How to use our new feature (Group 6)
- Run the RoadWatch App on desktop.
- After the application loads, click on the "Login" button in the top right corner of the application. This will open a login prompt in the top right of the application.
- After the Login prompt appears, click the "Register" button at the bottom of the prompt screen. This will open the registration prompt in the bottom right of the application.
- Enter a username (anything containing 3 or more characters) in the Username field, and a password (8 to 20 characters in length, at least one capital letter, one special character, and one number) into the Password and Confirm Password fields.
- Click the "Submit" button at the bottom of the registration prompt.
- After the registration prompt disappears, click the "Login" button once again.
- Use the same login information used to register, and click "Log In"
You are now logged in and can access previous features such as moving the pin and submitting a hazard report.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
