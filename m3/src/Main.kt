import java.awt.BorderLayout
import java.awt.GridLayout
import javax.swing.JButton
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JScrollPane
import javax.swing.JTextArea
import javax.swing.JTextField
import javax.swing.SwingUtilities

fun main() {
//    task111()
//     task112()
     task113()
}

// 11.1: x и y — целые числа; результат — квадрат меньшего.
open class TwoNumbers(val x: Int, val y: Int) {
    fun info(): String = "x = $x, y = $y"

    fun squareOfMinimum(): Long {
        val minimum = minOf(x, y).toLong()
        return minimum * minimum
    }
}

// 11.2: дополнительное вещественное поле z.
class ThreeNumbers(x: Int, y: Int, val z: Double) : TwoNumbers(x, y) {
    fun productWithMinimum(): Double = z * minOf(x, y)
}

// 11.3: численность указана в тысячах человек.
open class Party(
    val name: String,
    val members: Double,
    val votes: Double
) {
    open fun quality(): Double = 0.3 * members + 0.7 * votes

    fun info(): String =
        "Партия: $name\nЧисленность: ${format(members)} тыс. человек\n" +
            "Голоса на последних выборах: ${format(votes)}%"
}

class PartyWithHistory(
    name: String,
    members: Double,
    votes: Double,
    val previousMembers: Double
) : Party(name, members, votes) {
    override fun quality(): Double {
        val q = super.quality()
        return when {
            members > previousMembers -> 1.2 * q
            members < previousMembers -> 0.8 * q
            else -> q
        }
    }
}

fun task111() {
    showForm("11.1 — квадрат меньшего числа", listOf("Целое число x", "Целое число y")) { fields ->
        val object111 = TwoNumbers(parseInt(fields[0]), parseInt(fields[1]))
        "${object111.info()}\nКвадрат меньшего числа: ${object111.squareOfMinimum()}"
    }
}

fun task112() {
    showForm(
        "11.2 — класс-потомок",
        listOf("Целое число x", "Целое число y", "Вещественное число z")
    ) { fields ->
        val object112 = ThreeNumbers(
            parseInt(fields[0]), parseInt(fields[1]), parseDouble(fields[2])
        )
        "${object112.info()}, z = ${format(object112.z)}\n" +
            "Произведение z на меньшее из x и y: ${format(object112.productWithMinimum())}"
    }
}

fun task113() {
    showForm(
        "11.3 — качество партии",
        listOf(
            "Название партии",
            "Численность сейчас (тыс. человек)",
            "Голоса на выборах (%)",
            "Численность в прошлом году (тыс. человек)"
        )
    ) { fields ->
        val name = fields[0].trim()
        require(name.isNotEmpty()) { "Введите название партии." }
        val members = parseDouble(fields[1])
        val votes = parseDouble(fields[2])
        val previousMembers = parseDouble(fields[3])
        require(members >= 0 && previousMembers >= 0) { "Численность не может быть отрицательной." }
        require(votes in 0.0..100.0) { "Процент голосов должен быть от 0 до 100." }

        val party = PartyWithHistory(name, members, votes, previousMembers)
        val q = Party(name, members, votes).quality()
        "${party.info()}\nЧисленность в прошлом году: ${format(previousMembers)} тыс. человек\n" +
            "Q = ${format(q)}\nQp = ${format(party.quality())}"
    }
}

fun parseInt(text: String): Int =
    text.trim().toIntOrNull() ?: throw IllegalArgumentException("Введите целое число.")

fun parseDouble(text: String): Double {
    val number = text.trim().replace(',', '.').toDoubleOrNull()
    require(number != null && number.isFinite()) { "Введите вещественное число." }
    return number
}

fun format(number: Double): String = "%.2f".format(number)

fun showForm(title: String, labels: List<String>, calculate: (List<String>) -> String) {
    SwingUtilities.invokeLater {
        val window = JFrame(title)
        val inputs = labels.map { JTextField(18) }
        val form = JPanel(GridLayout(labels.size, 2, 8, 8))
        for (i in labels.indices) {
            form.add(JLabel(labels[i]))
            form.add(inputs[i])
        }

        val memo = JTextArea(8, 48)
        memo.isEditable = false
        memo.lineWrap = true
        memo.wrapStyleWord = true
        val button = JButton("Вычислить")
        button.addActionListener {
            memo.text = try {
                calculate(inputs.map { it.text })
            } catch (error: IllegalArgumentException) {
                error.message ?: "Проверьте введённые данные."
            }
        }

        val content = JPanel(BorderLayout(8, 8))
        content.add(form, BorderLayout.NORTH)
        content.add(button, BorderLayout.CENTER)
        content.add(JScrollPane(memo), BorderLayout.SOUTH)
        window.contentPane = content
        window.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        window.pack()
        window.setLocationRelativeTo(null)
        window.isVisible = true
    }
}
