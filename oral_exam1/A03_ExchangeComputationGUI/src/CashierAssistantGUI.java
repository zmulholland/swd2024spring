import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.FlowLayout;

public class CashierAssistantGUI extends JFrame {
    private final JTextField exchangeRateField;  // Text field for the exchange rate
    private final JTextField accountBalanceUsdField; // Text field for the balance of the account in USD
    private final JTextField accountBalanceSwdField; // Text field for the balance of the account in SWD dollars
    private final JTextField userInputField;       // Text field for the user's input

    private final JComboBox<String> optionsJComboBox;   // Combo box for the user's options
    private static final String[] names  =
            {"Initialize Balance", "Withdraw SWD", "Set Exchange Rate"};

    private int comboBoxOption = 0;         // Variable which stores which option is selected

    public CashierAssistantGUI() {
        super("Exchange Computation Tool");
        setLayout(new FlowLayout());
        exchangeRateField = new JTextField();
        exchangeRateField.setEditable(false);
        add(exchangeRateField);
        accountBalanceUsdField = new JTextField();
        accountBalanceUsdField.setEditable(false);
        add(accountBalanceUsdField);
        accountBalanceSwdField = new JTextField();
        accountBalanceSwdField.setEditable(false);
        add(accountBalanceSwdField);
        userInputField = new JTextField();
        add(userInputField);

        optionsJComboBox = new JComboBox<String>(names);        // Setting up JComboBox
        add(optionsJComboBox);

        optionsJComboBox.addItemListener(           // Determining which combo box option is selected
                new ItemListener() // anonymous inner class
                {
                    // handle JComboBox event
                    @Override
                    public void itemStateChanged(ItemEvent event) {
                        // determine whether item selected
                        if (event.getStateChange() == ItemEvent.SELECTED) {
                            comboBoxOption = optionsJComboBox.getSelectedIndex();
                        }
                    }
                }

        );

    }


}
