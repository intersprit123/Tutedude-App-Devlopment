fun main() {
    val numbers = listOf(1, 2, 2, 3, 4, 4, 5, 1)
    val unique = numbers.distinct()
    println("Original list: $numbers")
    println("Without duplicates: $unique")
}
