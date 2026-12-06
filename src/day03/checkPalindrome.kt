package day03

fun isPalindrome(text: String): Boolean {
    var left = 0
    var right = text.length - 1

    while (left < right) {
        if (text[left] != text[right]) {
            return false
        }
        left++
        right--
    }
    return true
}

fun main() {
    val word = "level"
    println("Is '$word' a palindrome? ${isPalindrome(word)}") // Output: true
}




//Complexity Analysis
//
//• Time Complexity: \(O(n)\) because the loop compares up to \(n / 2\) character pairs.
//• Space Complexity: \(O(1)\) because it checks characters in place without creating a reversed copy of the string.