/**
 * Controller class for the "results.fxml" file
 *
 * @author Zack Mulholland
 */

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ResultsController {

    /**
     * Correct/incorrect label for the order of operations question
     */
    @FXML
    private Label orderOfOperations;

    /**
     * Correct/incorrect label for the planets question
     */
    @FXML
    private Label planetLabel;

    /**
     * Correct/incorrect label for the presidents question
     */
    @FXML
    private Label presidentsLabel;

    /**
     * Correct/incorrect label for the states question
     */
    @FXML
    private Label stateLabel;

    /**
     * Correct/incorrect label for the multiplication question
     */
    @FXML
    private Label tenTimesTen;

    /**
     * Label for displaying how many the user got right
     */
    @FXML
    private Label totalLabel;

    /**
     * Called automatically when the results.fxml GUI is set as the scene. Initializes all the labels
     */
    @FXML
    private void initialize() {
        // Check to see if the presidents question is right, update the label accordingly
        if (QuizGUIApp.getResult(0)) {
            presidentsLabel.setText("Correct");
        } else {
            presidentsLabel.setText("Incorrect");
        }

        // Order of operations question
        if (QuizGUIApp.getResult(1)) {
            orderOfOperations.setText("Correct");
        } else {
            orderOfOperations.setText("Incorrect");
        }

        // States question
        if (QuizGUIApp.getResult(2)) {
            stateLabel.setText("Correct");
        } else {
            stateLabel.setText("Incorrect");
        }

        // Planets question
        if (QuizGUIApp.getResult(3)) {
            planetLabel.setText("Correct");
        } else {
            planetLabel.setText("Incorrect");
        }

        // Multiplication question
        if (QuizGUIApp.getResult(4)) {
            tenTimesTen.setText("Correct");
        } else {
            tenTimesTen.setText("Incorrect");
        }

        // For loop that uses a counting variable to determine how many out of five are correct
        int count = 0;
        for (int i = 0; i < 5; ++i) {
            if (QuizGUIApp.getResult(i)) {
                count++;
            }
        }

        // Setting the total amount correct to the label
        totalLabel.setText(count + " out of 5");
    }

}
