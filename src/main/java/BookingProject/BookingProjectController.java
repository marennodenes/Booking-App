package BookingProject;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class BookingProjectController extends Application { // extende med Application betyr at klassen vil håndtere JavaFX-applikasjonen

    private BookingSystem bookingSystem;
    public BookingProjectController(BookingSystem bookingSystem) {
        this.bookingSystem = bookingSystem;
    }

    @FXML
    private AnchorPane anchor1, anchor2;

    @FXML
    private void switchToAnchor2() {
        anchor1.setVisible(false);
        anchor2.setVisible(true);
    }

    @FXML
    private void switchToAnchor1() {
        anchor1.setVisible(true);
        anchor2.setVisible(false);
    }

    @FXML
    private void switchToExcelFile() {
        anchor1.setVisible(false);
        anchor2.setVisible(false);
        // skriver ut excel-filen
        BookingFile file = new BookingFile();
        bookingSystem.writeToFile(file); // skriver til fil
        file.readFromFile("Bookings.xlsx"); // leser fra fil og viser i appen
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Last inn FXML-filen
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/BookingProject/App.fxml"));
        
        // Sett opp controller
        loader.setController(new BookingProjectController());

        // Hent root (AnchorPane) fra FXML
        AnchorPane root = loader.load();

        // Sett scenen
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Booking System");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
