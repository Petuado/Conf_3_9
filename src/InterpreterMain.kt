import java.io.File
import kotlin.system.exitProcess

object InterpreterMain {
    @JvmStatic
    fun main(args: Array<String>) {
        try {
            require(args.size == 4) {
                "Usage: interpret.sh input.bin dump.csv start end"
            }

            val program = File(args[0]).readBytes()
            val output = File(args[1])
            val start = args[2].toLong()
            val end = args[3].toLong()

            val interpreter = Interpreter()

            interpreter.execute(program)

            output.writeText(interpreter.dump(start, end))

            println("Program executed successfully")
            println("Memory dump: ${output.path}")
        } catch (error: Exception) {
            System.err.println(error.message)
            exitProcess(1)
        }
    }
}