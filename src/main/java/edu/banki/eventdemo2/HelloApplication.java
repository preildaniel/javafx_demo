package edu.banki.eventdemo2;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        VBox root = new VBox();
        Text msg = new Text("Hello JavaFx from Scene!");
        Button exit = new Button("Exit");

        exit.setOnAction(e -> {
            System.out.println("Egy kilépés esemény történt");
            Platform.exit();
        });

        root.getChildren().addAll(msg, exit);

        Scene scene = new Scene(root, 320, 240);

        stage.setTitle("Hello World!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}