/** Команды и разрядность их операндов. */
enum class Opcode(val code: Int, val widths: List<Int>) {
    LOAD_CONST(0, listOf(29)), READ(3, listOf(26)),
    WRITE(4, emptyList()), SHR(2, listOf(26, 26))
}

data class Instruction(val opcode: Opcode, val operands: List<Long>) {
    init {
        require(operands.size == opcode.widths.size) { "Wrong operand count" }
        operands.zip(opcode.widths).forEach { (value, width) ->
            require(value in 0 until (1L shl width)) { "Operand out of range" }
        }
    }

    fun fields(): String = (listOf(opcode.code.toLong()) + operands)
        .mapIndexed { index, value -> "${'A' + index}=$value" }
        .joinToString(", ")
}
