fun add(a: Double, b: Double): Double = a + b
fun subtract(a: Double, b: Double): Double = a - b
fun multiply(a: Double, b: Double): Double = a * b
fun divide(a: Double, b: Double): Double? {
    return if (b != 0.0) a / b else null
}

fun main() {
    print("Enter first number: ")
    val a = readln().toDouble()
    print("Enter second number: ")
    val b = readln().toDouble()

    println("Add: ${add(a, b)}")
    println("Subtract: ${subtract(a, b)}")
    println("Multiply: ${multiply(a, b)}")
    val div = divide(a, b)
    if (div != null) {
        println("Divide: $div")
    } else {
        println("Cannot divide by zero")
    }
}
