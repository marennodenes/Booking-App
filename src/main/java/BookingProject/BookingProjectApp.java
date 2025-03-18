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
            System.out.println("2: Avslutt");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" :
                    controller.makeBooking();
                    break;

                case "2" :
                    break;

                default:
                    System.out.println("Avslutter applikasjonen");
                    break;
            }
        }
    }

    // lukk scanner
    scanner.close();
}
