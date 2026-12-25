fun main() {
    val items = listOf("apple", "banana", "apple", "orange", "banana", "apple")
    val frequency = items.groupingBy { it }.eachCount()
    println("List: $items")
    println("Frequencies:")
    for ((element, count) in frequency) {
        println("$element -> $count")
    }
}
