package domain.usecase

class FindLongestWordUseCase {
    fun execute(text: String): String? {
        if(text.isBlank()) return null

        val cleanText = text.replace(Regex("[^a-zA-Z\\s]"), "")

        return cleanText
            .split(Regex("\\s+"))
            .filter { it.isNotEmpty() }
            .maxByOrNull { it.length }
    }
}