fun main() {
    val summary = summarizeGrades(listOf(70, 85, 90))
    check(summary.max == 90)
    check(summary.average == 81.66666666666667)
    println("OK")
}
