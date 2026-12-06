package day03

fun findSecondLargest(numbers: IntArray): Int? {
    if (numbers.size < 2) return null

    var largest = Int.MIN_VALUE
    var secondLargest = Int.MIN_VALUE

    for (num in numbers) {
        if (num > largest) {
            secondLargest = largest
            largest = num
        } else if (num > secondLargest && num != largest) {
            secondLargest = num
        }
    }

    return if (secondLargest == Int.MIN_VALUE) null else secondLargest
}

fun main() {
    val arr = intArrayOf(10, 30, 20)
    println("Second largest: ${findSecondLargest(arr)}") // Output: 20
}



//Complexity Analysis
//
//• Time Complexity: \(O(n)\) because the array is traversed in a single pass.
//• Space Complexity: \(O(1)\) because only two tracking variables are stored in memory.