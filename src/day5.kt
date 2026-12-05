import kotlin.text.Regex

class Day5 {

    fun partOne(file: String) {
        dayFive(file, false)
    }

    fun partTwo(file: String) {
        dayFive(file, true)
    }

    private fun dayFive(file: String, partTwo: Boolean) {
        val buttons = input(file).first().split(" ")//.map { it.substring(1, it.length - 1) }
        val buttonsCombos = mutableMapOf(0 to "")
        var buttonPresses = 0
        do {
            for ((key, value) in buttonsCombos.toMap()) {
                for (button in buttons) {
                    val foundValue = pressButton(key, button)
                    if (!buttonsCombos.keys.contains(foundValue) && foundValue.toString().length < 5) {
                        buttonsCombos[foundValue] = value + button
                    }
                }
            }
            buttonPresses++
        } while (buttonPresses != (if (partTwo) 20 else 3))
        print(file, partTwo, buttonsCombos.keys.sum().toString())
    }

    private fun pressButton(other: Int, button: String): Int {
        val number = Regex("\\d")
        when {
            button.matches(Regex("\\[\\d]")) -> return ("" + other + number.find(button)!!.value).toInt()
            button.matches(Regex("\\[\\*\\d]")) -> return other * number.find(button)!!.value.toInt()
            button.matches(Regex("\\[/\\d]")) -> return other / number.find(button)!!.value.toInt()
            button.matches(Regex("\\[\\d->\\d]")) -> return other.toString().replace(number.findAll(button).first().value, number.findAll(button).last().value).toInt()
            button.matches(Regex("\\[oct]")) -> return other.toString(8).toInt()
            button.matches(Regex("\\[bksp]")) -> return if (other.toString().length == 1) 0 else other.toString().dropLast(1).toInt()
        }
        return 0
    }
}