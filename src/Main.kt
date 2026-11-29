fun main() {

    val seedData = SeedData()

    val authenticationManager = AuthenticationManager(seedData)
    val studentMenu = StudentMenu(seedData)
    val administratorMenu = AdministratorMenu(seedData)

    while (true) {

        println("\n======================================")
        println(" CAMPUS COMMUNITY MANAGEMENT SYSTEM")
        println("======================================")
        println("1. Student login")
        println("2. Administrator login")
        println("3. Exit")
        println("--------------------------------------")

        print("Choose an option (1-3): ")

        when (readlnOrNull()?.trim()) {

            "1" -> {

                val student = authenticationManager.loginStudent()

                if (student != null) {
                    studentMenu.showMenu(student)
                }
            }

            "2" -> {

                val administrator =
                    authenticationManager.loginAdministrator()

                if (administrator != null) {
                    administratorMenu.showMenu()
                }
            }

            "3", null -> {
                println("\nThank you for using the system.")
                return
            }

            else -> {
                println("Invalid option. Please choose 1-3.")
            }
        }
    }
}
