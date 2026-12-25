fun main() {
    print("Enter a string: ")
    val input = readln().lowercase()
    var count = 0
    for (ch in input) {
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            count++
        }
    }
    println("Number of vowels: $count")
}
