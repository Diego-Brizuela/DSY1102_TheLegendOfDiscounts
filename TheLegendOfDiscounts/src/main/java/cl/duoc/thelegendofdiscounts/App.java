package cl.duoc.thelegendofdiscounts;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("venta_de_videojuegos-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 1100, 650);
        stage.setTitle("The Legend Of Discounts");
        stage.setScene(scene);
        stage.show();
    }
}