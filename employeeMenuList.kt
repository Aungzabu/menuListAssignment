data class Employee(val id: Int, val name: String, val salary: Double)

fun main() {

    val empList = mutableListOf<Employee>()
    var choice: Int

    do {
        println("1. View Employee List")
        println("2. Add Employee")
        println("3. Update Employee")
        println("4. Delete Employee")
        println("0. Exit")
        print("Enter a choice: ")

        choice = readLine()?.trim()?.toIntOrNull() ?: -1

        when (choice) {

            1 -> {
                if (empList.isEmpty()) {
                    println("No employees available.")
                } else {
                    println("Employee List")
                    empList.forEach {
                        println("ID: ${it.id} | Name: ${it.name} | Salary: ${it.salary}")
                    }
                }
            }

            2 -> {
                var addMore = "y"
                while (addMore == "y") {

                    print("Enter employee ID: ")
                    val id = readLine()?.trim()?.toIntOrNull() ?: 0

                    print("Enter employee Name: ")
                    val name = readLine()?.trim().orEmpty()

                    print("Enter employee Salary: ")
                    val salary = readLine()?.trim()?.toDoubleOrNull() ?: 0.0

                    empList.add(Employee(id, name, salary))
                    println("Employee added successfully!")

                    print("Add another employee? (y/n): ")
                    addMore = readLine()?.trim()?.lowercase().orEmpty()
                }
            }

            3 -> {
                print("Enter employee ID to update: ")
                val updateId = readLine()?.trim()?.toIntOrNull()

                val employee = empList.find { it.id == updateId }

                if (employee == null) {
                    println("Employee not found.")
                } else {

                    print("Enter new name (leave blank to keep '${employee.name}'): ")
                    val newName = readLine()?.trim().orEmpty()

                    print("Enter new salary (leave blank to keep ${employee.salary}): ")
                    val newSalaryInput = readLine()?.trim()
                    val newSalary = newSalaryInput?.toDoubleOrNull() ?: employee.salary

                    val updatedEmployee = Employee(
                        id = employee.id,
                        name = if (newName.isEmpty()) employee.name else newName,
                        salary = newSalary
                    )

                    empList[empList.indexOf(employee)] = updatedEmployee

                    println("Employee updated successfully!")
                }
            }

            4 -> {
                print("Enter employee ID to delete: ")
                val delId = readLine()?.trim()?.toIntOrNull()

                val removed = empList.removeIf { it.id == delId }

                if (removed) println("Employee deleted successfully!")
                else println("Employee not found.")
            }

            // Exit
            0 -> println("Exit program")

            else -> println("Invalid choice. Please try again.")
        }

        println()

    } while (choice != 0)
}
