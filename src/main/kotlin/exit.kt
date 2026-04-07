fun getExitMessage(code: Int): String? {
    return when (code) {
        130 -> "An infinite loop has occurred.."
        1 -> "An error has occurred.."
        0 -> "The program has executed successfully.."
        else -> null
    }
}

fun collectKnownExitCode(code: Int, result: MutableList<Pair<Int, String>>) {
    val message = getExitMessage(code)
    if (message != null) {
        result.add(Pair(code, message))
    }
}

fun forLoop(): List<Pair<Int, String>> {
    val results = mutableListOf<Pair<Int, String>>()
    for (i in 130 downTo 0) {
        collectKnownExitCode(i, results)
    }

    return results
}

fun whileLoop(exitCode: Int): List<Pair<Int, String>> {
    var number = exitCode
    val results = mutableListOf<Pair<Int, String>>()

    while (number >= 0) {
        collectKnownExitCode(number, results)
        number--
    }
    return results
    */
}
