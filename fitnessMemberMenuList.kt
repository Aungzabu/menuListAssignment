data class FitnessMember(
    val id: Int,
    val name: String,
    val age: Int,
    val membershipType: String
)

fun main() {

    val memberList = mutableListOf<FitnessMember>()
    var choice: Int

    do {
        println("1. View Fitness Members")
        println("2. Add Fitness Member")
        println("3. Update Fitness Member")
        println("4. Delete Fitness Member")
        println("0. Exit")
        print("Enter a choice: ")

        choice = readLine()?.trim()?.toIntOrNull() ?: -1

        when (choice) {

            1 -> {
                if (memberList.isEmpty()) {
                    println("No fitness members available.")
                } else {
                    println("Fitness Member List")
                    memberList.forEach {
                        println("ID: ${it.id} | Name: ${it.name} | Age: ${it.age} | Type: ${it.membershipType}")
                    }
                }
            }

            2 -> {
                var addMore = "y"
                while (addMore == "y") {

                    print("Enter Member ID: ")
                    val id = readLine()?.trim()?.toIntOrNull() ?: 0

                    print("Enter Member Name: ")
                    val name = readLine()?.trim().orEmpty()

                    print("Enter Age: ")
                    val age = readLine()?.trim()?.toIntOrNull() ?: 0

                    print("Enter Membership Type (Basic/Premium/VIP): ")
                    val membershipType = readLine()?.trim().orEmpty()

                    memberList.add(
                        FitnessMember(
                            id,
                            name,
                            age,
                            membershipType
                        )
                    )

                    println("Fitness member added successfully!")

                    print("Add another member? (y/n): ")
                    addMore = readLine()?.trim()?.lowercase().orEmpty()
                }
            }

            3 -> {
                print("Enter Member ID to update: ")
                val updateId = readLine()?.trim()?.toIntOrNull()

                val member = memberList.find { it.id == updateId }

                if (member == null) {
                    println("Fitness member not found.")
                } else {

                    print("Enter new name (leave blank to keep '${member.name}'): ")
                    val newName = readLine()?.trim().orEmpty()

                    print("Enter new age (leave blank to keep ${member.age}): ")
                    val newAgeInput = readLine()?.trim()
                    val newAge = newAgeInput?.toIntOrNull() ?: member.age

                    print("Enter new membership type (leave blank to keep '${member.membershipType}'): ")
                    val newType = readLine()?.trim().orEmpty()

                    val updatedMember = FitnessMember(
                        id = member.id,
                        name = if (newName.isEmpty()) member.name else newName,
                        age = newAge,
                        membershipType = if (newType.isEmpty()) member.membershipType else newType
                    )

                    memberList[memberList.indexOf(member)] = updatedMember

                    println("Fitness member updated successfully!")
                }
            }

            4 -> {
                print("Enter Member ID to delete: ")
                val delId = readLine()?.trim()?.toIntOrNull()

                val removed = memberList.removeIf { it.id == delId }

                if (removed) println("Fitness member deleted successfully!")
                else println("Member not found.")
            }

            0 -> println("Exiting program...")

            else -> println("Invalid choice. Try again.")
        }

        println()

    } while (choice != 0)
}
