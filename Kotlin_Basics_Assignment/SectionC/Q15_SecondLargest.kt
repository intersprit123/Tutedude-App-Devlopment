fun main() {
    val numbers = listOf(10, 25, 47, 47, 19, 32)
    val distinctSorted = numbers.distinct().sortedDescending()
    println("List: $numbers")
    if (distinctSorted.size >= 2) {
        println("Second largest element: ${distinctSorted[1]}")
    } else {
        println("List does not have a second largest element")
    }
}
