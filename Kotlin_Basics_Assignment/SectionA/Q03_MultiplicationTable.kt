fun main() {
    print("Enter a number: ")
    val num = readln().toInt()
    for (i in 1..10) {
        println("$num x $i = ${num * i}")
    }
}
