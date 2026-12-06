package day03

fun sumOfArray(numbers: IntArray): Int {
    var total = 0
    for (num in numbers) {
        total += num
    }
    return total
}

fun main() {
    val arr = intArrayOf(1, 2, 3)
    println("Sum of array: ${sumOfArray(arr)}") // Output: 6
}



//Complexity Analysis
//
//• Time Complexity: \(O(n)\) because every element in the array of size \(n\) is visited once.
//• Space Complexity: \(O(1)\) because only a single extra variable (total) is used regardless of array size.