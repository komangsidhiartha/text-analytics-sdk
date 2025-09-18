package domain.usecase

import kotlin.math.ceil

class CalculateReadingTimeUseCase {
    fun execute(text: String, wordsPerMinute: Int): Int {
        val wordCount = GetWordCountUseCase().execute(text)

        if(wordCount == 0 || wordsPerMinute == 0) return 0

        return ceil(wordCount.toDouble() / wordsPerMinute).toInt()
    }
}