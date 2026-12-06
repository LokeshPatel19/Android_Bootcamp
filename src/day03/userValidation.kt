package day03

fun validateName(name: String): Boolean {
    // Returns true if the name is not empty or filled with only spaces
    return name.isNotBlank()
}

fun validateEmail(email: String): Boolean {
    // Email must contain '@'
    if (!email.contains("@")) {
        return false
    }

    // Find the position of '@' to check what comes after it
    val indexOfAt = email.indexOf("@")
    val domainPart = email.substring(indexOfAt + 1)

    // Domain part must not be blank and should contain at least one dot (.)
    return domainPart.isNotBlank() && domainPart.contains(".")
}

fun validatePassword(password: String): Boolean {
    // Password must be at least 8 characters long
    return password.length >= 8
}

fun registerUser(name: String, email: String, password: String): Boolean {
    val isNameValid = validateName(name)
    val isEmailValid = validateEmail(email)
    val isPasswordValid = validatePassword(password)

    // Prints helpful logs to understand what passed or failed
    println("Checking registration for: $name")
    println("- Name Valid: $isNameValid")
    println("- Email Valid: $isEmailValid")
    println("- Password Valid: $isPasswordValid")

    // Returns true only if ALL conditions are true
    if (isNameValid && isEmailValid && isPasswordValid) {
        println("SUCCESS: User registration completed successfully!\n")
        return true
    } else {
        println("FAILED: Registration rejected due to invalid fields.\n")
        return false
    }
}

fun main() {

    // Test 1: All valid inputs
    registerUser("Rahul Sharma", "rahul@example.com", "securePass123")

    // Test 2: Invalid Name (Blank)
    registerUser("   ", "john@gmail.com", "mypassword")

    // Test 3: Invalid Email (Missing real domain / dot)
    registerUser("Aman", "aman@com", "strongpwd99")

    // Test 4: Invalid Password (Too short)
    registerUser("Priya", "priya@outlook.com", "short")
}
