import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class BasicCalculatorController {

    @FXML
    private TextField textField;

    @FXML
    private void buttonPressed(ActionEvent event) {
        String value = ((Button)event.getSource()).getText();
        if (Character.isDigit(value.charAt(0))) {
            textField.appendText(value);
        } else if (value.charAt(0) == 'C') {
            textField.setText("");
        }
    }

}
