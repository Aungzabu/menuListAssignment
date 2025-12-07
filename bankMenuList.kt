data class Account(val id: Int, val name: String, var amount: Double)

fun main() {

    val accList = mutableListOf<Account>()
    var choice: Int

    do {
        println("1. View Accounts")
        println("2. Create Account")
        println("3. Deposit")
        println("4. Withdraw")
        println("5. Delete Account")
        println("0. Exit")
        print("Enter a choice: ")

        choice = readLine()?.trim()?.toIntOrNull() ?: -1

        when (choice) {

            1 -> {
                if (accList.isEmpty()) {
                    println("No accounts found.")
                } else {
                    println("Account Info:")
                    accList.forEach {
                        println("ID: ${it.id} | Name: ${it.name} | Amount: ${it.amount}")
                    }
                }
            }

            2 -> {
                var addMore = "y"
                while (addMore == "y") {

                    print("Enter account ID: ")
                    val id = readLine()?.trim()?.toIntOrNull() ?: 0

                    print("Enter account Name: ")
                    val name = readLine()?.trim().orEmpty()

                    print("Enter amount: ")
                    val amount = readLine()?.trim()?.toDoubleOrNull() ?: 0.0

                    accList.add(Account(id, name, amount))
                    println("Account created successfully!")

                    print("Create another account? (y/n): ")
                    addMore = readLine()?.trim()?.lowercase().orEmpty()
                }
            }

            3 -> {
                print("Enter Account ID to deposit: ")
                val id = readLine()?.trim()?.toIntOrNull()

                val account = accList.find { it.id == id }

                if (account == null) {
                    println("Account not found.")
                } else {
                    print("Enter deposit amount: ")
                    val deposit = readLine()?.trim()?.toDoubleOrNull() ?: 0.0

                    account.amount += deposit
                    println("Deposit successful! New balance: ${account.amount}")
                }
            }

            4 -> {
                print("Enter Account ID to withdraw: ")
                val id = readLine()?.trim()?.toIntOrNull()

                val account = accList.find { it.id == id }

                if (account == null) {
                    println("Account not found.")
                } else {
                    print("Enter withdraw amount: ")
                    val withdraw = readLine()?.trim()?.toDoubleOrNull() ?: 0.0

                    if (withdraw > account.amount) {
                        println("Insufficient balance!")
                    } else {
                        account.amount -= withdraw
                        println("Withdraw successful! New balance: ${account.amount}")
                    }
                }
            }

            5 -> {
                print("Enter Account ID to delete: ")
                val delId = readLine()?.trim()?.toIntOrNull()

                val removed = accList.removeIf { it.id == delId }

                if (removed) println("Account deleted successfully!")
                else println("Account not found.")
            }

            0 -> println("Exit program")

            else -> println("Invalid choice. Please try again.")
        }

        println()

    } while (choice != 0)
}
