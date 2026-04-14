class Student {
    private var grade: Int = 0

    fun setGrade(newGrade: Int) {
        if (newGrade in 0..100) {
            grade = newGrade
        } else {
            println("Geçersiz not")
        }
    }

    fun getGrade(): Int {
        return grade
    }
}

fun main() {
    val student = Student()

    student.setGrade(85)
    println("Not: ${student.getGrade()}")

    student.setGrade(150)
}