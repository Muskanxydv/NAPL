
fun main() {

    println("Hello Kotlin!!!")
    println("\nEMPLOYEE BONUS")

    print("Enter department code (IT/HR/SALES): ")
    val dept_code = readLine()!!.uppercase()

    print("Enter years of experience: ")
    val experience = readLine()!!.toInt()

    print("Enter employee salary: ")
    val salary = readLine()!!.toDouble()

    val bonusPercentage = when {
        dept_code == "IT" && experience > 5 -> 20
        dept_code == "HR" && experience > 3 -> 15
        dept_code == "SALES" && experience > 2 -> 12
        else -> 10
    }

    val bonusAmount = salary * bonusPercentage / 100

    println("Bonus Percentage: $bonusPercentage%")
    println("Bonus Amount: Rs. $bonusAmount")
    println("\nDIGIT AVERAGE")

    print("Enter an integer: ")
    var num = kotlin.math.abs(readLine()!!.toLong())

    var sum = 0L
    var count = 0

    if (num == 0L) {
        count = 1
    }

    while (num > 0) {
        val digit = num % 10
        sum += digit
        count++
        num /= 10
    }

    val average = sum.toDouble() / count

    println("Sum of digits: $sum")
    println("Number of digits: $count")
    println("Average of digits: $average")
}
