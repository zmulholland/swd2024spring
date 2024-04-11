/**
 *
 *
 * @author Zack Mulholland
 */

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class QuizGUIController {

    private ObservableList<String> comboBoxOptions =
            FXCollections.observableArrayList("Iowa", "Mississippi", "North Dakota", "New Orleans");

    @FXML
    private ComboBox<String> fakeBox;

    @FXML
    private void initialize() {
        fakeBox.setItems(comboBoxOptions);
    }

}
