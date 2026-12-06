package day03

import kotlin.math.abs

fun findGcd(a: Int, b: Int): Int {
    var num1 = abs(a)
    var num2 = abs(b)

    while (num2 != 0) {
        val remainder = num1 % num2
        num1 = num2
        num2 = remainder
    }
    return num1
}

fun main() {
    val a = 12
    val b = 18
    println("GCD of $a and $b: ${findGcd(a, b)}") // Output: 6
}




//Complexity Analysis
//
//• Time Complexity: \(O(\log(\min(a, b)))\) because the remainder reduces the problem size exponentially on each step.
//• Space Complexity: \(O(1)\) because the iterative approach uses a constant amount of memory.