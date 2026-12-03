class Day1 {

    fun partOne(file: String) {
        dayOne(file, false)
    }

    fun partTwo(file: String) {
       dayOne(file, true)
    }

    private fun dayOne(file: String, partTwo: Boolean) {
        val containerIds = input(file)
        val ids = emptyMap<Int, Int>().toMutableMap()
        containerIds.forEach {
            val value = Integer.parseInt(it)
            val count = ids.getOrElse(value) { 0 }
            ids[value] = count + 1
        }
        val sorted = if (partTwo) ids.entries.sortedBy { it.value } else ids.entries.sortedByDescending { it.value }
        val answer = sorted.take(3).map { it.key }.reduce { acc, num -> acc * num }
        print(file, partTwo, answer.toString())
    }
}