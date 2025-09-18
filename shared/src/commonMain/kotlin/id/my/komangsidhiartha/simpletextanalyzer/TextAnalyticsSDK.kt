package id.my.komangsidhiartha.simpletextanalyzer

interface TextAnalyticsSDK {
    fun getWordCount(text: String): Int
    fun getLongestWord(text: String): String?
    fun calculateEstimatedReadingTime(text: String, wordPerMinute: Int = 200): Int
}