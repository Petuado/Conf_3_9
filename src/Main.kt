import java.io.File
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    try {
        require(args.size in 2..3 && (args.size == 2 || args[2] == "--test")) {
            "Usage: run.sh input.csv output.bin [--test]"
        }
        val instructions = Assembler.parse(File(args[0]).readText())
        if (args.contains("--test")) instructions.forEach { println(it.fields()) }
    } catch (error: Exception) {
        System.err.println(error.message)
        exitProcess(1)
    }
}
