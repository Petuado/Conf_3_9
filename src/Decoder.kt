object Decoder {
    fun decode(bytes: ByteArray): Instruction {
        require(bytes.size == 7)

        var word = 0L

        for (i in bytes.indices) {
            word = word or
                    ((bytes[i].toLong() and 0xFFL) shl (i * 8))
        }

        val code = (word and 7L).toInt()

        val opcode = Opcode.values().firstOrNull {
            it.code == code
        } ?: error("Unknown opcode: $code")

        var shift = 3

        val operands = opcode.widths.map { width ->
            val mask = (1L shl width) - 1
            val value = (word ushr shift) and mask
            shift += width
            value
        }

        return Instruction(opcode, operands)
    }
}