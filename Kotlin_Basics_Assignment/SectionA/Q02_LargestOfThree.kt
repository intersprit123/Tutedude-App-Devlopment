fun findLargest(a: Int, b: Int, c: Int): Int {
    return if (a >= b && a >= c) {
        a
    } else if (b >= a && b >= c) {
        b
    } else {
        c
    }
}

fun main() {
    print("Enter first number: ")
    val a = readln().toInt()
    print("Enter second number: ")
    val b = readln().toInt()
    print("Enter third number: ")
    val c = readln().toInt()
    println("Largest number is: ${findLargest(a, b, c)}")
}
