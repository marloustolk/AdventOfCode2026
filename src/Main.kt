import java.io.File

fun main() {
    Day1().partOne("day_1_example")
    Day1().partTwo("day_1_example")
    Day2().partOne("day_2_example")
    Day2().partTwo("day_2_example_part_2")
    Day3().partOne("day_3_example")
    Day3().partTwo("day_3_example_part_2")
    Day4().partOne("day_4_example")
    Day4().partTwo("day_4_example_part_2")
    Day5().partOne("day_5_example")
    Day5().partTwo("day_5_example")
}

fun input(file: String): List<String> {
    return File("src/resources/$file.txt").readLines()
}

fun print(file: String, partTwo: Boolean, answer: String) {
    val dayNumber = file.split("_")[1]
    val partTwoText = if (partTwo) { " part 2" } else { "       " }
    println("Answer for day $dayNumber$partTwoText: $answer")
}
