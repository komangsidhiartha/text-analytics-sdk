package id.my.komangsidhiartha.simpletextanalyzer

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform