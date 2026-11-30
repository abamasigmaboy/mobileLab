import kotlin.random.Random

fun main() {
    val n = Random.nextInt(100, 1001)
    println("Случайное значение n: $n")
    println("Простые числа не больше $n с палиндромной двоичной записью:")

    for (number in 2..n) {
        val binary = number.toString(2)
        if (isPrime(number) && binary == binary.reversed()) {
            println("$number — $binary")
        }
    }
}

fun isPrime(number: Int): Boolean {
    if (number < 2) return false
    var divisor = 2
    while (divisor <= number / divisor) {
        if (number % divisor == 0) return false
        divisor++
    }
    return true
}
