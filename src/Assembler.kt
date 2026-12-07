/** Разбирает CSV без заголовка: мнемоника и целые операнды. */
object Assembler {
    fun parse(text: String): List<Instruction> = text.lineSequence()
        .mapIndexedNotNull { index, line ->
            if (line.isBlank()) null else parseLine(line, index + 1)
        }.toList()

    private fun parseLine(line: String, number: Int): Instruction {
        try {
            val fields = line.split(',').map { it.trim() }
            return Instruction(Opcode.valueOf(fields.first()),
                fields.drop(1).map { it.toLong() })
        } catch (error: IllegalArgumentException) {
            throw IllegalArgumentException("Line $number: ${error.message}", error)
        }
    }
}
