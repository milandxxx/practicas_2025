package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();

        // CARGA FRONTEND LOCAL
        webView.getEngine().load(
            getClass().getResource("/frontend/login.html").toExternalForm()
        );

        // O CARGA BACKEND FASTAPI
        // webView.getEngine().load("http://localhost:8000");

        BorderPane root = new BorderPane(webView);
        Scene scene = new Scene(root, 1200, 800);

        stage.setTitle("Sistema de Tienda - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
