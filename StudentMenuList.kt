data class Student(val id: Int, val name: String, val score: Int)

fun main() {

    val stdList = mutableListOf<Student>()
    var choice: Int

    do {
        println("1. View Student List")
        println("2. Add Student")
        println("3. Update Student")
        println("4. Delete Student")
        println("0. Exit")
        print("Enter a choice: ")

        choice = readLine()?.trim()?.toIntOrNull() ?: -1

        when (choice) {

            1 -> {
                if (stdList.isEmpty()) {
                    println("No students available.")
                } else {
                    println("Student List")
                    stdList.forEach {
                        println("ID: ${it.id} | Name: ${it.name} | Score: ${it.score}")
                    }
                }
            }

            2 -> {
                var addMore = "y"
                while (addMore == "y") {

                    print("Enter student ID: ")
                    val id = readLine()?.trim()?.toIntOrNull() ?: 0

                    print("Enter student Name: ")
                    val name = readLine()?.trim().orEmpty()

                    print("Enter student Score: ")
                    val score = readLine()?.trim()?.toIntOrNull() ?: 0

                    stdList.add(Student(id, name, score))
                    println("Student added successfully!")

                    print("Add another student? (y/n): ")
                    addMore = readLine()?.trim()?.lowercase().orEmpty()
                }
            }

            3 -> {
                print("Enter student ID to update: ")
                val updateId = readLine()?.trim()?.toIntOrNull()

                val student = stdList.find { it.id == updateId }

                if (student == null) {
                    println("Student not found.")
                } else {
                    print("Enter new name : ")
                    val newName = readLine()?.trim().orEmpty()

                    print("Enter new score : ")
                    val newScoreInput = readLine()?.trim()
                    val newScore = newScoreInput?.toIntOrNull() ?: student.score

                    val updatedStudent = Student(
                        id = student.id,
                        name = if (newName.isEmpty()) student.name else newName,
                        score = newScore
                    )

                    stdList[stdList.indexOf(student)] = updatedStudent

                    println("Student updated successfully!")
                }
            }

            4 -> {
                print("Enter student ID to delete: ")
                val delId = readLine()?.trim()?.toIntOrNull()

                val removed = stdList.removeIf { it.id == delId }

                if (removed) println("Student deleted successfully!")
                else println("Student not found.")
            }

            0 -> println("Exit program")

            else -> println("Invalid choice. Please try again.")
        }

        println()

    } while (choice != 0)
}
