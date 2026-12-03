
fun student(name: String, age: Int = 20, city: String = "Mohali") {
    println("Name: $name")
    println("Age: $age")
    println("City: $city")
}

fun numbers(vararg nums: Int) {
    println("Numbers:")
    for (n in nums) {
        print("$n ")
    }
    println()
}

fun calculate(list: List<Int>, operation: (Int) -> Int) {
    val result = list.map { operation(it) }
    println("Result: $result")
}

fun main() {

    println("Default Parameters")
    student("Yuvraj")
    student("Manshi", 22, "Delhi")

    println("\nNamed Arguments")
    student(city = "Chandigarh", name = "Lalit", age = 21)

    println("\nVararg Function")
    numbers(10, 20, 30, 40, 50)

    println("\nHigher Order Function")
    val list = listOf(1, 2, 3, 4, 5)

    calculate(list) { it * it }
}
