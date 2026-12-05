class Day4 {

    fun partOne(file: String) {
        dayFour(file, false)
    }
    
    fun partTwo(file: String) {
        dayFour(file, true)
    }

    private fun dayFour(file: String, partTwo: Boolean) {
        val barcodes = input(file)
        var instructions = 0

        if (partTwo) {
            instructions += findInstruction(barcodes.joinToString(""))
        } else {
            for (barcode in barcodes) {
                instructions += findInstruction(barcode)
            }
        }
        print(file, partTwo, instructions.toString())
    }

    private fun findInstruction(barcode: String): Int {
        var foundInstruction: Boolean
        var length = 0
        do {
            length++
            foundInstruction = true
            val instruction = barcode.substring(0, length).toMutableList()
            var index = 0
            for (color in barcode) {
                val instructionColor = instruction[index]
                if (instructionColor == '?' && color != '?') {
                    instruction[index] = color
                } else if (color != '?' && instructionColor != color) {
                    foundInstruction = false
                    break
                }
                if (instruction.size == index + 1) {
                    index = 0
                } else {
                    index++
                }
            }
//                if (foundInstruction) {
//                    println("$barcode instruction: ${instruction.joinToString("")}")
//                }
        } while (!foundInstruction)
        return length
    }
}