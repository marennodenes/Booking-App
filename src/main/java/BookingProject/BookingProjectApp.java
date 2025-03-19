package BookingProject;

import java.util.Scanner;

public class BookingProjectApp {
    // Starter opp appen, og styrer interaksjonene med brukeren

    public static void main(String[] args) {
        // opprette et nytt BookingSystem-objekt
        BookingSystem bookingSystem = new BookingSystem();

        // Opprett en BookingProjectController og send inn bookingSystem
        BookingProjectController controller = new BookingProjectController(bookingSystem);

        // Start applikasjonen
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) { // 'while true'
            System.out.println("\nVelkommen! Her kan du legge inn bookingen din.");
            System.out.println("1: Opprett en booking");
            System.out.println("2: Se bookinger. (KUN for ansatte)");
            System.out.println("3: Avslutt");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> controller.makeBooking();

                case "2" -> {
                    System.out.println("Bookinger:");
                    
                }

                case "3" -> {
                    System.out.println("Avslutter");
                    running = false;
                }

                default -> System.out.println("Ugyldig valg. Vennligst prøv igjen.");
            }
        }
        // lukk scanner
        scanner.close();
    }
}
