
class Student(
    private var rollNo: Int,
    private var name: String,
    private var course: String,
    private var percentage: Double
) {
    fun acceptData() {
        print("Enter Roll No: ")
        rollNo = readLine()!!.toInt()

        print("Enter Name: ")
        name = readLine()!!

        print("Enter Course: ")
        course = readLine()!!

        print("Enter Percentage: ")
        percentage = readLine()!!.toDouble()
    }

    fun displayData() {
        println("\nStudent Details")
        println("Roll No: $rollNo")
        println("Name: $name")
        println("Course: $course")
        println("Percentage: $percentage%")
    }
}

fun main() {
    val s1 = Student(1, "Yuvraj", "BCA", 85.5)
    val s2 = Student(2, "Manshi", "BCA", 90.0)
    val s3 = Student(3, "Lalit", "MCA", 78.5)

    println("Enter details of first student:")
    s1.acceptData()
    s1.displayData()

    println("\nEnter details of second student:")
    s2.acceptData()
    s2.displayData()

    println("\nEnter details of third student:")
    s3.acceptData()
    s3.displayData()
}
