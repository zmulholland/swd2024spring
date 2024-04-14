/**
 *
 *
 * @author Zack Mulholland
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class QuizGUIController {

    private ObservableList<String> comboBoxOptions =
            FXCollections.observableArrayList("Iowa", "Mississippi", "North Dakota", "New Orleans");

    private String[] planets =
            new String[]{"Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune"};

    @FXML
    private RadioButton additionButton;

    @FXML
    private RadioButton divisionButton;

    @FXML
    private RadioButton multiplicationButton;

    @FXML
    private ToggleGroup orderOfOperations;

    @FXML
    private RadioButton parenthesesButton;

    @FXML
    private CheckBox presidentFranklin;

    @FXML
    private CheckBox presidentJefferson;

    @FXML
    private CheckBox presidentLincoln;

    @FXML
    private CheckBox presidentMadison;

    @FXML
    private CheckBox presidentWashington;

    @FXML
    private ComboBox<String> fakeBox;

    @FXML
    private ListView<String> planetList;

    @FXML
    private TextField tenTimesTen;

    @FXML
    private CheckBox iAgreeBox;

    @FXML
    private void initialize() {
        // Set the items of the combo box
        fakeBox.setItems(comboBoxOptions);
        // Set the items of the planet list
        planetList.getItems().setAll(planets);

        planetList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    @FXML
    void submitButtonPressed(ActionEvent event) {
        if (iAgreeBox.isSelected()) {
            if (!presidentFranklin.isSelected() && !presidentMadison.isSelected() && presidentJefferson.isSelected()
            && presidentWashington.isSelected() && presidentLincoln.isSelected()) {
                QuizGUIApp.setResult(0, true);
            } else {
                QuizGUIApp.setResult(0, false);
            }

            if (parenthesesButton.isSelected()) {
                QuizGUIApp.setResult(1, true);
            } else {
                QuizGUIApp.setResult(1, false);
            }

            try {
                if (fakeBox.getValue().equals("New Orleans")) {
                    QuizGUIApp.setResult(2, true);
                } else {
                    QuizGUIApp.setResult(2, false);
                }
            } catch (Exception e) {
                QuizGUIApp.setResult(2, false);
            }


            ObservableList<String> planets = planetList.getSelectionModel().getSelectedItems();
            if (planets.size() == 3 && planets.get(0).equals("Mercury")
                    && planets.get(1).equals("Venus") && planets.get(2).equals("Mars")) {
                QuizGUIApp.setResult(3, true);
            } else {
                QuizGUIApp.setResult(3, false);
            }

            if (tenTimesTen.getText().equals("100")) {
                QuizGUIApp.setResult(4, true);
            } else {
                QuizGUIApp.setResult(4, false);
            }

            QuizGUIApp.setScene("Results.fxml");
        } else {
            iAgreeBox.requestFocus();
        }
    }

}