fun main() {
    print("Enter marks (0-100): ")
    val marks = readln().toInt()
    val grade = when (marks) {
        in 90..100 -> "A+"
        in 80..89 -> "A"
        in 70..79 -> "B"
        in 60..69 -> "C"
        in 50..59 -> "D"
        in 0..49 -> "F"
        else -> "Invalid marks"
    }
    println("Grade: $grade")
}
