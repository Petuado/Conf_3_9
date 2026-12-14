class Interpreter {
    private val memory = mutableMapOf<Long, Long>()
    private val stack = mutableListOf<Long>()

    private fun pop(): Long {
        require(stack.isNotEmpty()) { "Stack is empty" }
        return stack.removeAt(stack.lastIndex)
    }

    private fun checkAddress(address: Long) {
        require(address in 0 until (1L shl 26)) {
            "Invalid memory address: $address"
        }
    }

    private fun read(address: Long): Long {
        checkAddress(address)
        return memory[address] ?: 0L
    }

    private fun write(address: Long, value: Long) {
        checkAddress(address)
        memory[address] = value
    }

    fun execute(program: ByteArray) {
        require(program.size % 7 == 0) {
            "Invalid binary file size"
        }

        memory.clear()
        stack.clear()

        var pc = 0

        while (pc < program.size) {
            val bytes = program.copyOfRange(pc, pc + 7)
            val instruction = Decoder.decode(bytes)

            when (instruction.opcode) {
                Opcode.LOAD_CONST -> {
                    stack.add(instruction.operands[0])
                }

                Opcode.READ -> {
                    stack.add(read(instruction.operands[0]))
                }

                Opcode.WRITE -> {
                    val value = pop()
                    val address = pop()
                    write(address, value)
                }

                Opcode.SHR -> {
                    error("SHR is not implemented yet")
                }
            }

            pc += 7
        }
    }

    fun dump(start: Long, end: Long): String {
        checkAddress(start)
        checkAddress(end)
        require(start <= end)

        return buildString {
            appendLine("address,value")

            for (address in start..end) {
                appendLine("$address,${read(address)}")
            }
        }
    }
}