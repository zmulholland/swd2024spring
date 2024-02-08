import javax.swing.JFrame;
import javax.swing.JTextField;
public class CashierAssistantGUI extends JFrame {
    private final JTextField exchangeRateField;  // Text field for the exchange rate
    private final JTextField accountBalanceUsdField; // Text field for the balance of the account in USD
    private final JTextField accountBalanceSwdField; // Text field for the balance of the account in SWD dollars
    private final JTextField userInputField;       // Text field for the user's input

    public CashierAssistantGUI() {
        super("Exchange Computation Tool");
        exchangeRateField = new JTextField();
        exchangeRateField.setEditable(false);
        accountBalanceUsdField = new JTextField();
        accountBalanceUsdField.setEditable(false);
        accountBalanceSwdField = new JTextField();
        accountBalanceSwdField.setEditable(false);
        userInputField = new JTextField();
    }


}
