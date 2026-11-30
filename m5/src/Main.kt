import kotlin.random.Random

fun main() {
    task1()
    // task2()
    // task3()
}

// 1. List: сдвиг происходит в том же списке, без дополнительного списка.
fun task1() {
    print("Введите числа через пробел: ")
    val numbers = mutableListOf<Int>()
    for (part in readln().trim().split(Regex("\\s+"))) {
        numbers.add(part.toIntOrNull() ?: throw IllegalArgumentException("Введите только целые числа."))
    }

    print("Введите индекс k (от 0 до ${numbers.lastIndex}): ")
    val k = readln().trim().toIntOrNull()
        ?: throw IllegalArgumentException("Индекс должен быть целым числом.")
    require(k in numbers.indices) { "Индекс должен быть от 0 до ${numbers.lastIndex}." }

    for (i in k until numbers.lastIndex) {
        numbers[i] = numbers[i + 1]
    }
    numbers.pop()
    println("Список после удаления: $numbers")
}

fun <T> MutableList<T>.pop(): T = removeAt(lastIndex)

// 2. Set: операции применяются по порядку — сначала к 1-му и 2-му, затем к 3-му.
fun <T> diff(
    first: Set<T>,
    second: Set<T>,
    third: Set<T>,
    symmetric: Boolean = true
): Set<T> {
    if (!symmetric) return first - second - third
    val firstResult = (first - second) union (second - first)
    return (firstResult - third) union (third - firstResult)
}

fun task2() {
    val first = List(8) { Random.nextInt(1, 16) }.toSet()
    val second = List(8) { Random.nextInt(1, 16) }.toSet()
    val third = List(8) { Random.nextInt(1, 16) }.toSet()
    println("Первое множество: $first")
    println("Второе множество: $second")
    println("Третье множество: $third")
    println("Симметричная разность: ${diff(first, second, third)}")
    println("Простая разность: ${diff(first, second, third, symmetric = false)}")
}

// 3. Map: ключ — имя ребёнка, значение — имя его родителя.
fun task3() {
    print("Введите количество элементов N: ")
    val n = readln().trim().toIntOrNull()
        ?: throw IllegalArgumentException("N должно быть целым числом.")
    require(n > 0) { "N должно быть положительным." }

    if (n == 1) {
        print("Введите имя родоначальника: ")
        val name = readln().trim()
        require(name.isNotEmpty()) { "Имя не может быть пустым." }
        println("$name 0")
        return
    }

    val parents = mutableMapOf<String, String>()
    val names = mutableSetOf<String>()
    println("Введите ${n - 1} строк: имя потомка и имя родителя через пробел.")
    repeat(n - 1) {
        val pair = readln().trim().split(Regex("\\s+"))
        require(pair.size == 2 && pair[0] != pair[1]) {
            "В строке должны быть два разных имени: потомок и родитель."
        }
        val (child, parent) = pair
        require(child !in parents) { "У потомка $child уже указан родитель." }
        parents[child] = parent
        names.add(child)
        names.add(parent)
    }

    require(names.size == n) { "Количество разных людей должно быть равно N." }
    val roots = names - parents.keys
    require(roots.size == 1) { "У дерева должен быть ровно один родоначальник." }

    val heights = mutableMapOf(roots.single() to 0)
    val visiting = mutableSetOf<String>()
    fun height(name: String): Int {
        heights[name]?.let { return it }
        require(visiting.add(name)) { "Обнаружен цикл в генеалогическом дереве." }
        val parent = parents[name] ?: throw IllegalArgumentException("Не найден родитель для $name.")
        val result = height(parent) + 1
        visiting.remove(name)
        heights[name] = result
        return result
    }

    for (name in names.sorted()) {
        println("$name ${height(name)}")
    }
}
