/**
 *
 *
 * @author Zack Mulholland
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class QuizGUIApp extends Application {
    /**
     * The main() method is ignored in correctly deployed JavaFX application.
     * main() serves only as fallback in case the application can not be
     * launched through deployment artifacts, e.g., in IDEs with limited FX
     * support. NetBeans ignores main().
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        Parent firstScene = FXMLLoader.load(getClass().getResource("QuizGUI.fxml"));

        Scene scene = new Scene(firstScene);

        stage.setScene(scene);
        stage.show();


    }

    private static Stage stage;

    public static void setScene(String name) {
        Parent root = null;
        try {
            root = FXMLLoader.load(QuizGUIApp.class.getResource(name));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.show();
    }

    public static final boolean[] questions = new boolean[5];
}
