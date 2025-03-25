package BookingProject;

import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class BookingProjectController { 

    private BookingSystem bookingSystem;

    @FXML
    private TextField nameField;

    @FXML
    private DatePicker startDateInput;

    @FXML
    private DatePicker endDateInput;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField numberOfGuestInput;

    @FXML
    private TextField bekreftetBookingTextField;

    public BookingProjectController() {
        this.bookingSystem = new BookingSystem();
    }

    // switche mellom de ulike sidene i sceneBuilder
    // referanser til de ulike 'sidene'
    @FXML
    private AnchorPane anchor1, anchor2;

    // metode for å bytte til den andre siden, anchor2
    @FXML
    private void switchToAnchor2() {
        anchor1.setVisible(false);
        anchor2.setVisible(true);
    }

    // metode for å gjøre en booking 
    @FXML
    private void makeBooking() {
        // Hent inn data fra brukergrensesnittet
        String name = nameField.getText();
        String phoneNumber = phoneNumberField.getText();
        String numberOfGuest = numberOfGuestInput.getText();
        Integer numberOfGuests = Integer.valueOf(numberOfGuest);
        if (name.isEmpty() || phoneNumber.isEmpty() || numberOfGuestInput == null || startDateInput.getValue() == null || endDateInput.getValue() == null) {
            // Bruker Alert slik at feilmeldingen synes for brukeren
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Feil");
            alert.setHeaderText("Alle felt må fylles ut!");
            alert.showAndWait();
            return; // stopper videre prosessering
        }

        LocalDate startDate = startDateInput.getValue();
        LocalDate endDate = endDateInput.getValue();
        
        // Lager et nytt BookRoom-objekt
        BookRoom booking = new BookRoom(name, startDate, endDate, numberOfGuests, phoneNumber, bookingSystem);
        booking.findRoom();
        booking.addNewBooking(bookingSystem);

        switchToAnchor2();  // Bytt til bekreftelsessiden når bookingen er gjort
    }

    // metode for å åpne excelfilen med bookinger
    @FXML
    private void switchToExcelFile() {
        anchor1.setVisible(false);
        anchor2.setVisible(false);
        // skriver ut excel-filen
        BookingSystem system = new BookingSystem();
        system.openSystem();
    }
}
