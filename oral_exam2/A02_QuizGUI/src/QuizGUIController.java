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


    }

    @FXML
    void submitButtonPressed(ActionEvent event) {
        if (iAgreeBox.isSelected()) {

        }
    }

}