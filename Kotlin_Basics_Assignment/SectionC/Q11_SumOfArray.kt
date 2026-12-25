fun main() {
    val numbers = intArrayOf(10, 20, 30, 40, 50)
    var sum = 0
    for (num in numbers) {
        sum += num
    }
    println("Array: ${numbers.joinToString()}")
    println("Sum of elements: $sum")
}
