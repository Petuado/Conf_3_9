import java.io.File

fun main() {
    val instructions = Assembler.parse(File("examples/spec.csv").readText())
    check(instructions.map { it.fields() } == listOf(
        "A=0, B=448", "A=3, B=928", "A=4", "A=2, B=46, C=365"
    ))
    listOf("READ,-1", "READ,67108864", "WRITE,1", "SHR,1", "BAD", "READ,x")
        .forEach { check(runCatching { Assembler.parse(it) }.isFailure) }
    check(Assembler.parse("\n WRITE \n").size == 1)
    check(instructions.map { MachineCode.hex(MachineCode.encode(it)) } == listOf(
        "0x00, 0x0E, 0x00, 0x00, 0x00, 0x00, 0x00",
        "0x03, 0x1D, 0x00, 0x00, 0x00, 0x00, 0x00",
        "0x04, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00",
        "0x72, 0x01, 0x00, 0xA0, 0x2D, 0x00, 0x00"
    ))
    println("Parser and machine code tests passed")
}
