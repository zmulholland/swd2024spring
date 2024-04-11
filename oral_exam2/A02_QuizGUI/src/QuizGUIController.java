/**
 *
 *
 * @author Zack Mulholland
 */

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListView;


public class QuizGUIController {

    private ObservableList<String> comboBoxOptions =
            FXCollections.observableArrayList("Iowa", "Mississippi", "North Dakota", "New Orleans");

    private String[] planets =
            new String[]{"Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune"};

    @FXML
    private ComboBox<String> fakeBox;

    @FXML
    private ListView<String> planetList;

    @FXML
    private void initialize() {
        fakeBox.setItems(comboBoxOptions);
        planetList.getItems().setAll(planets);
    }

}
