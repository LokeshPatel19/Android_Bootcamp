package day03

fun factorial(n: Int): Long {
    require(n >= 0) { "Number must be non-negative" }
    if (n <= 1) return 1L
    return n * factorial(n - 1)
}

fun main() {
    val number = 5
    println("Factorial of $number: ${factorial(number)}") // Output: 120
}



//Complexity Analysis
//
//• Time Complexity: \(O(n)\) because the function calls itself \(n\) times until reaching the base case.
//• Space Complexity: \(O(n)\) due to the recursive call stack holding \(n\) frames in memory.