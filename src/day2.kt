class Day2 {

    fun partOne(file: String) {
        dayTwo(file, false)
    }

    fun partTwo(file: String) {
        dayTwo(file, true)
    }

    private fun dayTwo(file: String, partTwo: Boolean) {
        var program = input(file).first()
        val waypoints = "roygbv"

        if (partTwo) {
            val oldprogram = program.toMutableList()
            var position = 0
            val newprogram = buildString {
                repeat(program.length) {
                    while(!oldprogram.contains(waypoints[position])) {
                        position = (position - 1 + waypoints.length) % waypoints.length
                    }
                    oldprogram.remove(waypoints[position])
                    append(waypoints[position])
                }
            }
            program = newprogram
        }
        var position = 0
        var distance = 0
        for (waypoint in program) {
            do {
                distance++
                position = (position + 1) % waypoints.length
            } while (waypoints[position] != waypoint)
        }
        print(file, partTwo, distance.toString())
    }
}