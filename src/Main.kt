import java.io.File
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    try {
        require(args.size in 2..3 && (args.size == 2 || args[2] == "--test")) {
            "Usage: run.sh input.csv output.bin [--test]"
        }
        val instructions = Assembler.parse(File(args[0]).readText())
        val commands = instructions.map(MachineCode::encode)
        val output = commands.fold(java.io.ByteArrayOutputStream()) { stream, bytes ->
            stream.apply { write(bytes) }
        }.toByteArray()
        File(args[1]).writeBytes(output)
        println("Size: ${output.size} bytes")
        if (args.contains("--test")) commands.forEach { println(MachineCode.hex(it)) }
    } catch (error: Exception) {
        System.err.println(error.message)
        exitProcess(1)
    }
}
