import java.io.File

fun main() {
    val file = File("C:/User/androidstd/Desktop/text.txt")
    file.writeText("")
    val lines = mutableListOf<String>()
    var addMore = true

    while (addMore) {
        print("Ввeсти строку ? (да/нет): ")
        val read = readLine()?.lowercase()

        if (read == "нет") {
            addMore = false
        } else if (read == "да") {
            print("Введите строку : ")
            val line = readLine() ?: ""
            lines.add(line)
            if (file.length() == 0L) {
                file.writeText(line)
            } else {
                file.appendText("\n$line")
            }
        } else {
            println("Введите да или нет.")
        }
    }
    val dlina = lines.map { it.split("\\s+".toRegex()).filter { it.isNotEmpty() }.size}
    val vsego = lines.size
    val max = dlina.maxOrNull() ?: 0
    val min = dlina.minOrNull() ?: 0

    println("\nВсего $vsego строк")
    println("Макс. слов в строке: $max")
    println("Миню слов в строке : $min")

    lines.forEachIndexed { index, line ->
        println("${index + 1}: $line")
    }
    println("\nЗаменить строку? (да/нет):")
    val zamena = readLine()?.lowercase()
    if (zamena == "да"){
        print("Номер строки для замены (1-$vsego):")
        val lineNum = readLine()?.toIntOrNull()

        if (lineNum != null && lineNum in 1..vsego){
            print("Введите новою строку:")
            val newLine = readLine() ?: ""
            lines[lineNum- 1] = newLine
            lines.forEachIndexed { index, line ->
                println("${index + 1}: $line")
            }
        } else{
            println("неверный номер строки")
        }
    }
}else if ()