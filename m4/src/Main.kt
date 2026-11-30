import kotlin.random.Random

class NumberCalculator<T> where T : Number, T : Comparable<T> {
    fun sum(a: T, b: T): Double = a.toDouble() + b.toDouble()

    fun average(items: List<T>): Double {
        require(items.isNotEmpty()) { "Список для вычисления среднего не должен быть пустым." }
        return items.sumOf { it.toDouble() } / items.size
    }

    fun minmax(items: List<T>): Pair<T, T>? {
        if (items.isEmpty()) return null

        var minimum = items[0]
        var maximum = items[0]
        for (item in items) {
            if (item < minimum) minimum = item
            if (item > maximum) maximum = item
        }
        return minimum to maximum
    }
}

fun main() {
    val integers = List(8) { Random.nextInt(-20, 21) }
    val intCalculator = NumberCalculator<Int>()
    println("Целые числа: $integers")
    println("Сумма первых двух: ${intCalculator.sum(integers[0], integers[1])}")
    println("Среднее: ${intCalculator.average(integers)}")
    println("Минимум и максимум: ${intCalculator.minmax(integers)}")

    val doubles = List(8) { Random.nextInt(0, 101).toDouble() / 10 }
    val doubleCalculator = NumberCalculator<Double>()
    println("\nВещественные числа: $doubles")
    println("Сумма первых двух: ${doubleCalculator.sum(doubles[0], doubles[1])}")
    println("Среднее: ${doubleCalculator.average(doubles)}")
    println("Минимум и максимум: ${doubleCalculator.minmax(doubles)}")
    println("Пустой список: ${doubleCalculator.minmax(emptyList())}")
}
