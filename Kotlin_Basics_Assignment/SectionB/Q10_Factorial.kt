fun factorial(n: Int): Long {
    var result = 1L
    for (i in 1..n) {
        result *= i
    }
    return result
}

fun main() {
    print("Enter a non-negative integer: ")
    val n = readln().toInt()
    if (n < 0) {
        println("Factorial is not defined for negative numbers")
    } else {
        println("Factorial of $n is: ${factorial(n)}")
    }
}
