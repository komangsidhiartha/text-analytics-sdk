package id.my.komangsidhiartha

import domain.usecase.CalculateReadingTimeUseCase
import domain.usecase.FindLongestWordUseCase
import domain.usecase.GetWordCountUseCase
import id.my.komangsidhiartha.simpletextanalyzer.TextAnalyticsSDK
import id.my.komangsidhiartha.simpletextanalyzer.TextAnalyticsSDKImpl
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class TextAnalyticsSDKTest {
    private val sdk: TextAnalyticsSDK by lazy {
        TextAnalyticsSDKImpl(
            getWordCountUseCase = GetWordCountUseCase(),
            findLongestWordUseCase = FindLongestWordUseCase(),
            calculateReadingTimeUseCase = CalculateReadingTimeUseCase()
        )
    }

    @Test
    fun `getWordCount should return correct count for simple text`() {
        // Arrange
        val text = "This is a simple text"
        val expectedCount = 5

        // Act
        val actualCount = sdk.getWordCount(text)

        // Assert
        assertEquals(expectedCount, actualCount, "Word count should be 5")
    }

    @Test
    fun `findLongestWord should return the longest word`() {
        //Arrange
        val text = "The longest word here is probably 'longest'."
        val expectedLongestWord = "probably"

        //Act
        val actualLongestWord = sdk.getLongestWord(text)

        //Assert
        assertNotNull(actualLongestWord, "The result should not be null")
        assertEquals(expectedLongestWord, actualLongestWord, "Longest word should be 'probably'")
    }

    @Test
    fun `calculateEstimatedReadingTime should return correct reading time`() {
        // Arrange
        val text = List(400) { "word" }.joinToString(" ")
        val expectedReadingTime = 2

        // Act
        val actualReadingTime = sdk.calculateEstimatedReadingTime(text)

        // Assert
        assertEquals(expectedReadingTime, actualReadingTime, "Estimated reading time should be 2 minutes")
    }
}