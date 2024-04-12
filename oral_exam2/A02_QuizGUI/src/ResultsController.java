/**
 *
 *
 * @author Zack Mulholland
 */

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ResultsController {

    @FXML
    private Label orderOfOperations;

    @FXML
    private Label planetLabel;

    @FXML
    private Label presidentsLabel;

    @FXML
    private Label stateLabel;

    @FXML
    private Label tenTimesTen;

    @FXML
    private Label totalLabel;

    @FXML
    private void initialize() {
        if (QuizGUIApp.questions[0]) {
            presidentsLabel.setText("Correct");
        } else {
            presidentsLabel.setText("Incorrect");
        }

        if (QuizGUIApp.questions[1]) {
            orderOfOperations.setText("Correct");
        } else {
            orderOfOperations.setText("Incorrect");
        }

        if (QuizGUIApp.questions[2]) {
            stateLabel.setText("Correct");
        } else {
            stateLabel.setText("Incorrect");
        }

        if (QuizGUIApp.questions[3]) {
            planetLabel.setText("Correct");
        } else {
            planetLabel.setText("Incorrect");
        }

        if (QuizGUIApp.questions[4]) {
            tenTimesTen.setText("Correct");
        } else {
            tenTimesTen.setText("Incorrect");
        }

        int count = 0;
        for (int i = 0; i < 5; ++i) {
            if (QuizGUIApp.questions[i]) {
                count++;
            }
        }

        totalLabel.setText(count + " out of 5");
    }

}
