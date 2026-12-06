package day03

fun performOperation(
    a: Int,
    b: Int,
    operation: (Int, Int) -> Int
): Int {
    return operation(a, b)
}

fun main() {
    val x = 12
    val y = 5

    println("--- Testing Higher-Order Functions ---")

    // 1. Addition using a lambda
    val sum = performOperation(x, y) { a, b -> a + b }
    println("Addition ($x + $y) = $sum")

    // 2. Subtraction using a lambda
    val difference = performOperation(x, y) { a, b -> a - b }
    println("Subtraction ($x - $y) = $difference")

    // 3. Multiplication using a lambda
    val product = performOperation(x, y) { a, b -> a * b }
    println("Multiplication ($x * $y) = $product")

    // 4. Finding the larger number using an if-else statement inside the lambda
    val larger = performOperation(x, y) { a, b ->
        if (a > b) a else b
    }
    println("Larger Number between $x and $y = $larger")
}
