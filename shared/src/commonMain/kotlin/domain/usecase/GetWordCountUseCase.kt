package domain.usecase

class GetWordCountUseCase {
    fun execute(text: String): Int {
        if (text.isBlank()) return 0
        return text.split(Regex("\\s+")).filter { it.isNotEmpty() }.size
    }
 }