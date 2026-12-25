fun reverseString(str: String): String {
    return str.reversed()
}

fun main() {
    print("Enter a string: ")
    val input = readln()
    println("Reversed string: ${reverseString(input)}")
}
