import java.io.File

fun main() {
    val instructions = Assembler.parse(File("examples/spec.csv").readText())
    check(instructions.map { it.fields() } == listOf(
        "A=0, B=448", "A=3, B=928", "A=4", "A=2, B=46, C=365"
    ))
    listOf("READ,-1", "READ,67108864", "WRITE,1", "SHR,1", "BAD", "READ,x")
        .forEach { check(runCatching { Assembler.parse(it) }.isFailure) }
    check(Assembler.parse("\n WRITE \n").size == 1)
    println("Parser tests passed")
}
