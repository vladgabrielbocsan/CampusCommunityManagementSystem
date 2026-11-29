class StudentMenu(
    private val seedData: SeedData
) {

    private val eventViewer = StudentEventViewer(seedData)
    private val reservationManager = StudentReservationManager(seedData)
    private val reservationViewer = StudentReservationViewer(seedData)

    fun showMenu(student: Student) {

        while (true) {

            println("\n======================================")
            println("            STUDENT MENU")
            println("======================================")
            println("Logged in as: ${student.fullName}")
            println("Student ID: ${student.studentId}")
            println("--------------------------------------")
            println("1. View all community events")
            println("2. Search community events")
            println("3. Make an event reservation")
            println("4. View my reservations")
            println("5. Cancel a reservation")
            println("6. Logout and return to main menu")
            println("--------------------------------------")

            print("Choose an option (1-6): ")

            when (readlnOrNull()?.trim()) {

                "1" -> eventViewer.viewAllEvents()

                "2" -> eventViewer.searchEvents()

                "3" -> reservationManager.makeReservation(student)

                "4" -> reservationViewer.viewReservations(student)

                "5" -> reservationViewer.cancelReservation(student)

                "6", null -> {
                    println("\nLogged out successfully.")
                    return
                }

                else -> {
                    println("Invalid option. Please choose 1-6.")
                }
            }
        }
    }
}
