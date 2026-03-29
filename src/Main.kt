data class GradeSummary(
    val average: Double,
    val max: Int,
)

fun summarizeGrades(grades: List<Int>): GradeSummary {
    require(grades.isNotEmpty()) { "grades must not be empty" }
    return GradeSummary(
        average = grades.average(),
        max = grades.max(),
    )
}

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("usage: kotlin-gradebook <grade> <grade> ...")
        return
    }

    val grades = args.map(String::toInt)
    val summary = summarizeGrades(grades)
    println("average=${"%.2f".format(summary.average)}")
    println("max=${summary.max}")
}
