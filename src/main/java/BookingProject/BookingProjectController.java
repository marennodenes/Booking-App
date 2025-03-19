package BookingProject;

import java.time.LocalDate;
import java.util.Scanner;

public class BookingProjectController {
    // håndterer logikken for å lage bookinger

    
    private BookingSystem bookingSystem;

    public BookingProjectController(BookingSystem bookingSystem) {
        this.bookingSystem = bookingSystem;
    }


    // metode for å ta imot og behandle en ny bestilling. Simulerer en brukerinput
    public void makeBooking() {
        Scanner scanner = new Scanner(System.in);

        // Få brukerinput for å få bookingdetalsjene
        System.out.println("Navn: ");
        String name = scanner.nextLine();

        System.out.println("Startdato for oppholdet (yyyy-mm-dd): ");
        String startDateInput = scanner.nextLine();
        LocalDate startDate = LocalDate.parse(startDateInput); // gjør om fra String til LocalDate

        System.out.println("Utsjekkingsdato (yyyy-mm-dd): ");
        String endDateInput = scanner.nextLine();
        LocalDate endDate = LocalDate.parse(endDateInput); // gjør om fra String til LocalDate

        System.out.println("Antall gjester: ");
        String numberOfGuestsInput = scanner.nextLine();
        int numberOfGuests = Integer.parseInt(numberOfGuestsInput); // gjør om fra String til int

        System.out.println("Telefonnummer (8 siffer): ");
        String phoneNumber = scanner.nextLine();

        // Opprette ny booking
        BookRoom booking = new BookRoom(name, startDate, endDate, numberOfGuests, phoneNumber);

        // Finne rom som passer booking-bestillingen
        booking.findRoom();

        // Legge til bookingen i booking-systemet
        booking.addNewBooking(bookingSystem);

        // Melding om fullført bestilling
        System.out.println("Bestillingen er gjennomført!");
    }

    // metode for å skrive til og lese fra fil. vise bookinger i appen
    public void showBookings() {
        System.out.println("Bookinger:");
        BookingFile file = new BookingFile();
        bookingSystem.writeToFile(file); // skriver til fil
        file.readFromFile("Bookings.xlsx"); // leser fra fil og viser i appen
    }
}
