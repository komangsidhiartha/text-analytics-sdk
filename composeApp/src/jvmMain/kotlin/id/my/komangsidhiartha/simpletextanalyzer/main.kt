package id.my.komangsidhiartha.simpletextanalyzer

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import domain.usecase.CalculateReadingTimeUseCase
import domain.usecase.FindLongestWordUseCase
import domain.usecase.GetWordCountUseCase

fun main() = application {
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

    Window(
        onCloseRequest = ::exitApplication,
        title = "SimpleTextAnalyzer",
    ) {
        App()
    }
}