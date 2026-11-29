class AuthenticationManager(
    private val seedData: SeedData
) {

    fun loginStudent(): Student? {

        println("\n===== STUDENT LOGIN =====")

        print("Enter username: ")
        val username = readlnOrNull()?.trim().orEmpty()

        print("Enter password: ")
        val password = readlnOrNull().orEmpty()

        val student = seedData.students.find {
            it.username.equals(username, ignoreCase = true) &&
                    it.password == password
        }

        if (student == null) {
            println("\nInvalid username or password.")
            return null
        }

        println("\nLogin successful!")
        println("Welcome, ${student.fullName}!")

        return student
    }

    fun loginAdministrator(): Administrator? {

        println("\n===== ADMINISTRATOR LOGIN =====")

        print("Enter username: ")
        val username = readlnOrNull()?.trim().orEmpty()

        print("Enter password: ")
        val password = readlnOrNull().orEmpty()

        val administrator = seedData.administrator

        if (
            administrator.username.equals(
                username,
                ignoreCase = true
            ) &&
            administrator.password == password
        ) {
            println("\nAdministrator login successful!")
            return administrator
        }

        println("\nInvalid administrator username or password.")

        return null
    }
}
