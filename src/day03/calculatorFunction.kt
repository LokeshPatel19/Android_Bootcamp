package day03

fun add(a: Double, b: Double): Double {
    return a + b
}

fun subtract(a: Double, b: Double): Double {
    return a - b
}

fun multiply(a: Double, b: Double): Double {
    return a * b
}

// Returns null if dividing by zero, otherwise returns the result
fun divide(a: Double, b: Double): Double? {
    if (b == 0.0) {
        return null
    }
    return a / b
}

fun main() {
    val num1 = 12.0
    val num2 = 4.0
    val num3 = 0.0

    println("--- Testing Calculator Functions ---")

    // 1. Testing addition
    println("$num1 + $num2 = ${add(num1, num2)}")

    // 2. Testing subtraction
    println("$num1 - $num2 = ${subtract(num1, num2)}")

    // 3. Testing multiplication
    println("$num1 * $num2 = ${multiply(num1, num2)}")

    // 4. Testing valid division
    val validDivision = divide(num1, num2)
    println("$num1 / $num2 = $validDivision")

    // 5. Testing division by zero
    val zeroDivision = divide(num1, num3)
    if (zeroDivision == null) {
        println("$num1 / $num3 = Error: Division by zero is not allowed.")
    } else {
        println("$num1 / $num3 = $zeroDivision")
    }
}
