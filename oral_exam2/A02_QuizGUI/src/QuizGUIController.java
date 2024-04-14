/**
 * Controller for the GUI that displays the quiz
 *
 * @author Zack Mulholland
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class QuizGUIController {

    /**
     * This is needed to set the ComboBox options
     */
    private ObservableList<String> comboBoxOptions =
            FXCollections.observableArrayList("Iowa", "Mississippi", "North Dakota", "New Orleans");

    /**
     * This is needed to set the planets list
     */
    private String[] planets =
            new String[]{"Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune"};

    /**
     * The RadioButton for the addition option
     */
    @FXML
    private RadioButton additionButton;

    /**
     * The RadioButton for the division option
     */
    @FXML
    private RadioButton divisionButton;

    /**
     * The RadioButton for the multiplication option
     */
    @FXML
    private RadioButton multiplicationButton;

    /**
     * The group to ensure that only one RadioButton can be pressed
     */
    @FXML
    private ToggleGroup orderOfOperations;

    /**
     * The RadioButton for the parentheses option
     */
    @FXML
    private RadioButton parenthesesButton;

    /**
     * CheckBox for the "Benjamin Franklin" option
     */
    @FXML
    private CheckBox presidentFranklin;

    /**
     * CheckBox for the "Thomas Jefferson" option
     */
    @FXML
    private CheckBox presidentJefferson;

    /**
     * CheckBox for the "Abraham Lincoln" option
     */
    @FXML
    private CheckBox presidentLincoln;

    /**
     * CheckBox for the "John Madison" option
     */
    @FXML
    private CheckBox presidentMadison;

    /**
     * CheckBox for the "George Washington" option
     */
    @FXML
    private CheckBox presidentWashington;

    /**
     * The ComboBox for the states question
     */
    @FXML
    private ComboBox<String> fakeBox;

    /**
     * The ListView for the planets question
     */
    @FXML
    private ListView<String> planetList;

    /**
     * The TextField for the ten times ten question
     */
    @FXML
    private TextField tenTimesTen;

    /**
     * The checkbox for the user to indicate that their answers are their own
     */
    @FXML
    private CheckBox iAgreeBox;

    /**
     * Called automatically whenever the GUI is activated. Sets the options for the ComboBox and ListView, as well
     * as the mode for the ListView
     */
    @FXML
    private void initialize() {
        // Set the items of the combo box
        fakeBox.setItems(comboBoxOptions);
        // Set the items of the planet list
        planetList.getItems().setAll(planets);

        planetList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    /**
     * Called whenever the user hits the submit button
     * @param event
     */
    @FXML
    void submitButtonPressed(ActionEvent event) {
        // Only take action if the "I agree" box has been selected
        if (iAgreeBox.isSelected()) {
            // Check if all the right presidents are selected and set the questions array accordingly
            if (!presidentFranklin.isSelected() && !presidentMadison.isSelected() && presidentJefferson.isSelected()
            && presidentWashington.isSelected() && presidentLincoln.isSelected()) {
                QuizGUIApp.setResult(0, true);
            } else {
                QuizGUIApp.setResult(0, false);
            }

            // Order of operations question
            if (parenthesesButton.isSelected()) {
                QuizGUIApp.setResult(1, true);
            } else {
                QuizGUIApp.setResult(1, false);
            }

            // States quesion
            try {
                // If they didn't select an option, it will throw an error
                if (fakeBox.getValue().equals("New Orleans")) {
                    QuizGUIApp.setResult(2, true);
                } else {
                    QuizGUIApp.setResult(2, false);
                }
            } catch (Exception e) {
                // If no option was selected, ignore the error and just act like the user got the question wrong
                // (which is what happens if they don't answer any other question
                QuizGUIApp.setResult(2, false);
            }

            // Get all the items the user chose
            ObservableList<String> planets = planetList.getSelectionModel().getSelectedItems();
            // Make sure it is size three and check all three of them
            if (planets.size() == 3 && planets.get(0).equals("Mercury")
                    && planets.get(1).equals("Venus") && planets.get(2).equals("Mars")) {
                QuizGUIApp.setResult(3, true);
            } else {
                QuizGUIApp.setResult(3, false);
            }

            // Ten times ten question
            if (tenTimesTen.getText().equals("100")) {
                QuizGUIApp.setResult(4, true);
            } else {
                QuizGUIApp.setResult(4, false);
            }

            // Now set the scene to be the results page
            QuizGUIApp.setScene("Results.fxml");
        } else {
            // If the user didn't hit "I Agree," highlight that box so they know they have to hit it
            iAgreeBox.requestFocus();
        }
    }

}