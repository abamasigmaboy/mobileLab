import kotlin.random.Random

fun main() {
//    task1158()
     task1255()
}

fun task1158() {
    val precipitation = IntArray(12) { Random.nextInt(0, 201) }
    val months = arrayOf(
        "январь", "февраль", "март", "апрель", "май", "июнь",
        "июль", "август", "сентябрь", "октябрь", "ноябрь", "декабрь"
    )

    for (i in precipitation.indices) {
        println("${months[i]}: ${precipitation[i]}")
    }

    val total = precipitation[2] + precipitation[5] +
        precipitation[8] + precipitation[11]
    println("Общее число осадков за март, июнь, сентябрь и декабрь: $total")
}

fun task1255() {
    // Строка — месяц, столбец — сотрудник.
    val salaries = Array(12) { IntArray(18) { Random.nextInt(30_000, 100_001) } }
    val months = arrayOf(
        "январь", "февраль", "март", "апрель", "май", "июнь",
        "июль", "август", "сентябрь", "октябрь", "ноябрь", "декабрь"
    )

    for (month in salaries.indices) {
        println("${months[month]}: ${salaries[month].joinToString(", ")}")
        val average = salaries[month].average()
        println("Средняя зарплата: %.2f".format(average))
    }
}
