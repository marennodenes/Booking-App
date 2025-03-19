package BookingProject;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class BookingProjectController { 

    private BookingSystem bookingSystem;
    public BookingProjectController() {
        this.bookingSystem = bookingSystem;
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
    // metode for å åpne excelfilen med bookinger
    @FXML
    private void switchToExcelFile() {
        anchor1.setVisible(false);
        anchor2.setVisible(false);
        // skriver ut excel-filen
        BookingFile file = new BookingFile();
        bookingSystem.writeToFile(file); // skriver til fil
        file.readFromFile("Bookings.xlsx"); // leser fra fil og viser i appen
    }

    // metode for å gjøre en booking 
    @FXML
    private void makeBooking() {
        switchToAnchor2();  // Bytt til bekreftelsessiden når bookingen er gjort
    }
}
