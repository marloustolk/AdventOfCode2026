class Day3 {

    fun partOne(file: String) {
        dayThree(file, false)
    }
    
    fun partTwo(file: String) {
        dayThree(file, true)
    }

    private fun dayThree(file: String, partTwo: Boolean) {
        var squares = 0
        val trees = input(file).map { line -> "#".toRegex().findAll(line).map {it.range.first}.toList() }

        for (y in trees.indices) {
            for (xIndex in trees[y].indices) {
                val x = trees[y][xIndex]

                if (partTwo) {
                    for (yIndex in (y + 1)..<trees.size) {
                        for (xIndex2 in trees[yIndex].indices) {

                            val x2 = trees[yIndex][xIndex2]
                            val xDiff = x2 - x
                            val yDiff = yIndex - y

                            if (xDiff <= 0) continue

                            val pointB = Point(y + yDiff, x + xDiff)
                            if (notExists(pointB, trees)) continue

                            val pointC = Point(pointB.y + xDiff, pointB.x - yDiff)
                            if (notExists(pointC, trees)) continue

                            val pointD = Point(pointC.y - yDiff, pointC.x - xDiff)
                            if (notExists(pointD, trees)) continue

                            squares++
                        }
                    }
                }
                for (x2Index in (xIndex + 1)..<trees[y].size) {
                    val x2 = trees[y][x2Index]
                    val y2 = y + x2 - x
                    if (trees.size > y2 && trees[y2].containsAll(listOf(x, x2))) {
                        squares++
                    }
                }
            }
        }
        print(file, partTwo, squares.toString())
    }

    private fun notExists(
        pointB: Point,
        trees: List<List<Int>>
    ): Boolean = pointB.y >= (trees.size) || trees[pointB.y].indexOf(pointB.x) < 0
    
    class Point(var y: Int, var x: Int)
}