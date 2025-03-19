package BookingProject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class BookingProjectApp extends Application { // extende med Application betyr at klassen vil håndtere JavaFX-applikasjonen. trengs for å bruke start()
    // Starter opp appen, og styrer interaksjonene med brukeren

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Last inn første scenen (Scene1) ved oppstart
        AnchorPane root = FXMLLoader.load(getClass().getResource("App.fxml"));
        
        // Opprett en scene med root (Scene1)
        Scene scene = new Scene(root);
        
        // Sett scene og tittel for hovedvinduet
        primaryStage.setTitle("Booking App");
        primaryStage.setScene(scene);
        
        // Vis hovedvinduet
        primaryStage.show();
    }

    public static void main(String[] args) {
        Application.launch(args); // Starter applikasjonen
    }
}
