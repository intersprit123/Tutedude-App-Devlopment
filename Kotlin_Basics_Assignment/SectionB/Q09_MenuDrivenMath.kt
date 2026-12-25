fun main() {
    println("1. Addition")
    println("2. Subtraction")
    println("3. Multiplication")
    println("4. Division")
    print("Enter your choice (1-4): ")
    val choice = readln().toInt()

    print("Enter first number: ")
    val a = readln().toDouble()
    print("Enter second number: ")
    val b = readln().toDouble()

    when (choice) {
        1 -> println("Result: ${a + b}")
        2 -> println("Result: ${a - b}")
        3 -> println("Result: ${a * b}")
        4 -> {
            if (b != 0.0) println("Result: ${a / b}")
            else println("Cannot divide by zero")
        }
        else -> println("Invalid choice")
    }
}
