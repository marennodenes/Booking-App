package BookingProject;

import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class BookingProjectController { 

    private BookingSystem system = new BookingSystem();

    @FXML
    private TextField Name;

    @FXML
    private DatePicker startDateInput;

    @FXML
    private DatePicker endDateInput;

    @FXML
    private TextField phoneNumber;

    @FXML
    private TextField numberOfGuestInput;

    @FXML
    private TextField BekreftetBooking;

    // switche mellom de ulike sidene i sceneBuilder
    // referanser til de ulike 'sidene'
    @FXML
    private AnchorPane anchor1;

    // metode for å bytte til den andre siden, anchor2
    @FXML
    private void confirmVisible() {
        BekreftetBooking.setVisible(true);

    }

    // metode for å gjøre en booking 
    @FXML
    public void makeBooking() {
        // Hent inn data fra brukergrensesnittet

        System.out.println("kaller ikke på denne");

        String name = Name.getText();
        String phoneNumberInput = phoneNumber.getText();
        String numberOfGuest = numberOfGuestInput.getText();
        int numberOfGuests = Integer.parseInt(numberOfGuestInput.getText());
        if (name.isEmpty() || phoneNumberInput.isEmpty() || numberOfGuest.isEmpty() || startDateInput.getValue() == null || endDateInput.getValue() == null) {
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
        BookRoom booking = new BookRoom(name, startDate, endDate, numberOfGuests, phoneNumberInput, system);
        System.out.println(booking);
        booking.findRoom();
        booking.addNewBooking(system);


        confirmVisible();  // Vis bekrefte når bookingen er gjort
    }

    // metode for å åpne excelfilen med bookinger
    @FXML
    public void switchToExcelFile() {
        anchor1.setVisible(false);
        // skriver ut excel-filen
        // system.openSystem();
        System.out.println("Skrevet til fil");
    }

    public static void main(String[] args) {
        
        BookingProjectController controller = new BookingProjectController();
        controller.makeBooking();
    }
}
