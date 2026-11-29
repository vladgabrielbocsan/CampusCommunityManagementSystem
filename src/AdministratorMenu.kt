class AdministratorMenu(
    private val seedData: SeedData
) {

    private val eventViewer = AdministratorEventViewer(seedData)
    private val eventManager = AdministratorEventManager(seedData)
    private val eventCanceller = AdministratorEventCanceller(seedData)

    fun showMenu() {

        while (true) {

            println("\n======================================")
            println("         ADMINISTRATOR MENU")
            println("======================================")
            println("1. View all events")
            println("2. View upcoming events")
            println("3. View completed events")
            println("4. View cancelled events")
            println("5. Add new event")
            println("6. Modify existing event")
            println("7. Cancel an event")
            println("8. Return to main menu")
            println("--------------------------------------")

            print("Choose an option (1-8): ")

            when (readlnOrNull()?.trim()) {

                "1" -> eventViewer.viewAllEvents()

                "2" -> eventViewer.viewUpcomingEvents()

                "3" -> eventViewer.viewCompletedEvents()

                "4" -> eventViewer.viewCancelledEvents()

                "5" -> eventManager.addEvent()

                "6" -> eventManager.modifyEvent()

                "7" -> eventCanceller.cancelEvent()

                "8", null -> {
                    println("\nReturning to main menu...")
                    return
                }

                else -> {
                    println("Invalid option. Please choose 1-8.")
                }
            }
        }
    }
}
