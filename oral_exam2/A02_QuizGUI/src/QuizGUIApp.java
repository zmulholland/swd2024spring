/**
 * Application class for the quizGUI and the ResultsController. Main method but mostly just uses a start method.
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

    /**
     * Start method that is called when the program is run. Creates an initial stage with the QuizGUI.fxml file.
     * @param stage
     * @throws Exception
     */
    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        // Retrieve the GUI from the fxml file
        Parent firstScene = FXMLLoader.load(getClass().getResource("QuizGUI.fxml"));

        // Set the scene and show it
        Scene scene = new Scene(firstScene);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * The stage the program uses to display the GUIs
     */
    private static Stage stage;

    /**
     * Sets the scene of the display. This method is static to allow the controllers to call it without
     * creating an object
     * @param name The name of the fxml file to be set as the next scene
     */
    public static void setScene(String name) {
        Parent root = null;         // Initialize the root to be nothing
        try {
            // Load the file
            root = FXMLLoader.load(QuizGUIApp.class.getResource(name));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Set the scene and display it
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * An array that stores the user's results of their answers. Field is static so that the data can be "transferred"
     * between the two controllers.
     */
    private static final boolean[] questions = new boolean[5];

    /**
     * Getter for the questions array
     * @param index The index of the question array to be returned
     * @return The result of that question
     */
    public static boolean getResult(int index) {
        return questions[index];
    }

    /**
     * Setter for the questions array
     * @param index The index of the array to be set
     * @param result The data to set the index to
     */
    public static void setResult(int index, boolean result) {
        questions[index] = result;
    }
}
