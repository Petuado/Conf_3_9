/** Упаковывает поля в семибайтовую команду little-endian. */
object MachineCode {
    private const val COMMAND_BYTES = 7
    private const val OPCODE_BITS = 3
    private const val BYTE_BITS = 8
    private const val BYTE_MASK = 0xFFL

    fun encode(instruction: Instruction): ByteArray {
        var word = instruction.opcode.code.toLong()
        var shift = OPCODE_BITS
        instruction.operands.zip(instruction.opcode.widths).forEach { (value, width) ->
            word = word or (value shl shift)
            shift += width
        }
        return ByteArray(COMMAND_BYTES) { index ->
            ((word ushr (index * BYTE_BITS)) and BYTE_MASK).toByte()
        }
    }

    fun hex(bytes: ByteArray): String = bytes.joinToString(", ") {
        "0x%02X".format(it.toInt() and BYTE_MASK.toInt())
    }
}
