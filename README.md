This is a Kotlin Multiplatform project targeting Android, iOS, Web, Desktop (JVM), Server.

* [/composeApp](./composeApp/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./composeApp/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./composeApp/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./composeApp/src/jvmMain/kotlin)
    folder is the appropriate location.

* [/iosApp](./iosApp/iosApp) contains iOS applications. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/server](./server/src/main/kotlin) is for the Ktor server application.

* [/shared](./shared/src) is for the code that will be shared between all targets in the project.
  The most important subfolder is [commonMain](./shared/src/commonMain/kotlin). If preferred, you
  can add code to the platform-specific folders here too.

### Text Analytics SDK

This project includes a `TextAnalyticsSDK` for performing simple text analysis. The SDK is defined in the `shared` module and can be used by all targets.

The SDK provides the following features:
- Get word count
- Find the longest word
- Calculate estimated reading time

The SDK is implemented in the `TextAnalyticsSDKImpl` class and uses the following use cases:
- `GetWordCountUseCase`
- `FindLongestWordUseCase`
- `CalculateReadingTimeUseCase`

Here is an example of how to use the SDK:

```Kotlin
    val getWordCountUseCase = GetWordCountUseCase()
    val findLongestWordUseCase = FindLongestWordUseCase()
    val calculateReadingTimeUseCase = CalculateReadingTimeUseCase()

    val sdk: TextAnalyticsSDK = TextAnalyticsSDKImpl(
        getWordCountUseCase = getWordCountUseCase,
        findLongestWordUseCase = findLongestWordUseCase,
        calculateReadingTimeUseCase = calculateReadingTimeUseCase
    )

    val sampleText = "Speechify is a fast-growing environment where you can help shape the culture."
    println("---Analyzing Text from Server Module---")
    println("| Text: \"$sampleText\" |")
    println("---------------------------------------")
    println("| Word Count: ${sdk.getWordCount(sampleText)} |")
    println("| Longest Word: ${sdk.getLongestWord(sampleText)} |")
    println("| Estimated Reading Time: ${sdk.calculateEstimatedReadingTime(sampleText)} minutes |")
    println("---------------------------------------")
    println("\n--- SDK Test Complete. Starting Ktor Server... ---\n")
```

The SDK is used in the `server` module to analyze text and in the `androidUnitTest` module to explore sharing between Android and server.

### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run Desktop (JVM) Application

To build and run the development version of the desktop app, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:run
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:run
  ```

### Build and Run Server

To build and run the development version of the server, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :server:run
  ```
- on Windows
  ```shell
  .\gradlew.bat :server:run
  ```

### Build and Run Web Application

To build and run the development version of the web app, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
1. Install [Node.js](https://nodejs.org/en/download) (which includes `npm`)
2. Build Kotlin/JS shared code:
   - on macOS/Linux
     ```shell
     ./gradlew :shared:jsBrowserDevelopmentLibraryDistribution
     ```
   - on Windows
     ```shell
     .\gradlew.bat :shared:jsBrowserDevelopmentLibraryDistribution
     ```
3. Build and run the web application
   ```shell
   npm install
   npm run start
   ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…