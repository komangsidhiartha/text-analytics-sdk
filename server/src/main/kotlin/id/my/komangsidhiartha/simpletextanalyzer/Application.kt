package id.my.komangsidhiartha.simpletextanalyzer

import domain.usecase.CalculateReadingTimeUseCase
import domain.usecase.FindLongestWordUseCase
import domain.usecase.GetWordCountUseCase
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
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

    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    routing {
        get("/") {
            call.respondText("Ktor: ${Greeting().greet()}")
        }
    }
}