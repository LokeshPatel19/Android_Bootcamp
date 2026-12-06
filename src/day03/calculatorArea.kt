package day03

// 1. Circle: Takes a Double
fun calculateArea(radius: Double): Double {
    return 3.14159 * radius * radius
}

// 2. Rectangle: Takes two Doubles
fun calculateArea(length: Double, width: Double): Double {
    return length * width
}

// 3. Square: Takes an Int (so it looks different from Circle)
fun calculateArea(side: Int): Double {
    return side.toDouble() * side.toDouble()
}

fun main() {
    // Test Circle (radius = 5.0)
    val circle = calculateArea(5.0)
    println("Circle Area: $circle")

    // Test Rectangle (length = 6.0, width = 4.0)
    val rectangle = calculateArea(6.0, 4.0)
    println("Rectangle Area: $rectangle")

    // Test Square (side = 5)
    val square = calculateArea(5)
    println("Square Area: $square")
}
