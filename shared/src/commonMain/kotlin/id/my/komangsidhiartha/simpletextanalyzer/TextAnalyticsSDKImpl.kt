package id.my.komangsidhiartha.simpletextanalyzer

import domain.usecase.CalculateReadingTimeUseCase
import domain.usecase.FindLongestWordUseCase
import domain.usecase.GetWordCountUseCase

class TextAnalyticsSDKImpl(
    private val getWordCountUseCase: GetWordCountUseCase,
    private val findLongestWordUseCase: FindLongestWordUseCase,
    private val calculateReadingTimeUseCase: CalculateReadingTimeUseCase
): TextAnalyticsSDK {
    override fun getWordCount(text: String): Int {
        return getWordCountUseCase.execute(text)
    }

    override fun getLongestWord(text: String): String? {
        return findLongestWordUseCase.execute(text)
    }

    override fun calculateEstimatedReadingTime(text: String, wordPerMinute: Int): Int {
        return calculateReadingTimeUseCase.execute(text, wordPerMinute)
    }
}