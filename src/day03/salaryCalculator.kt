package day03

fun calculateSalary(
    basic: Double,
    hra: Double = 0.0,
    bonus: Double = 0.0
): Double {
    return basic + hra + bonus
}

fun main() {

    // 1. Testing with only basic salary (hra and bonus default to 0.0)
    val salary1 = calculateSalary(30000.0)
    println("Only Basic Salary: ₹$salary1")

    // 2. Testing with Basic + HRA (bonus defaults to 0.0)
    val salary2 = calculateSalary(30000.0, 12000.0)
    println("Basic + HRA: ₹$salary2")

    // 3. Testing with Basic + HRA + Bonus
    val salary3 = calculateSalary(30000.0, 12000.0, 5000.0)
    println("Basic + HRA + Bonus: ₹$salary3")

    // Bonus Tip: You can also use named arguments to skip HRA but add a Bonus
    val salary4 = calculateSalary(basic = 30000.0, bonus = 4500.0)
    println("Basic + Bonus (No HRA): ₹$salary4")
}
