fun main() {
    print("Enter a number: ")
    val num = readln().toInt()
    if (num % 2 == 0) {
        println("$num is Even")
    } else {
        println("$num is Odd")
    }
}
