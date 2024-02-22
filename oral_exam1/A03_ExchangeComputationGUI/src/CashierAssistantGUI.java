/**
 * Contains the GUI for CashierAssistant. A no-argument constructor initializes the JTextFields, JComboBox,
 * JButton, and JTextArea, and the user's input box, the "close account" button, and the JComboBox for the user's
 * option all contain event handlers.
 *
 * @author Zack Mulholland
 */

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.JComboBox;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JButton;
import javax.swing.Box;

public class CashierAssistantGUI extends JFrame {
    /**
     * Private final JTextField that will display the exchange rate
     */
    private final JTextField exchangeRateField;  // Text field for the exchange rate
    /**
     * Private final JTextField that will display the account balance in USD
     */
    private final JTextField accountBalanceUsdField; // Text field for the balance of the account in USD
    /**
     * Private final JTextField that will display the account balance in SWD Dollars
     */
    private final JTextField accountBalanceSwdField; // Text field for the balance of the account in SWD dollars
    /**
     * Private final JTextField that will allow the user to input values
     */
    private final JTextField userInputField;       // Text field for the user's input

    /**
     * Private final JTextField that will display the denominations to give back
     */
    private final JTextArea denominationTextField;

    /**
     * Private final JComboBox that will hold the options for the user
     */
    private final JComboBox<String> optionsJComboBox;   // Combo box for the user's options

    /**
     * Button for the user to close the account
     */
    private final JButton closeAccountButton;
    /**
     * Array that holds the names for the JComboBox
     */
    private static final String[] names  =
            {"Initialize Balance", "Withdraw SWD", "Set Exchange Rate"};

    /**
     * Private integer that holds the option the user has selected
     */
    private int comboBoxOption = 0;         // Variable which stores which option is selected
    /**
     * The CashierAssistant object that this class operates on
     */
    private CashierAssistant assistant;         // The object that the GUI runs on

    /**
     * No-argument constructor, which initializes all variables and sets all handlers and layouts
     */
    public CashierAssistantGUI() {
        super("Exchange Computation Tool");
        setLayout(new GridLayout(3, 1));
        assistant = new CashierAssistant();     // Creating a new CashierAssistant object
        assistant.setUSDtoSWDExchangeRate(1.00);    // Initializing the exchange rate
        Box northBox = Box.createVerticalBox();   // vertical box for the top components
        Box middleBox = Box.createHorizontalBox();  // horizontal box for the user input
        // Initializing all text fields
        exchangeRateField = new JTextField(String.format("Current Exchange Rate: $%.2f SWD Dollars for every $1.00 USD",
                CashierAssistant.getUSDtoSWDExchangeRate()), 100);
        exchangeRateField.setEditable(false);       // User can't edit this
        accountBalanceUsdField = new JTextField(String.format("Current balance: $%.2f USD", assistant.getBalance()),
                50);
        accountBalanceUsdField.setEditable(false);  // User can't edit this
        accountBalanceSwdField = new JTextField(String.format("Current balance: $%.2f SWD dollars",
                assistant.getBalance() * CashierAssistant.getUSDtoSWDExchangeRate()), 50);
        accountBalanceSwdField.setEditable(false);  // User can't edit this
        userInputField = new JTextField();
        TextFieldHandler textBoxHandler = new TextFieldHandler();
        userInputField.addActionListener(textBoxHandler);


        closeAccountButton = new JButton("Close Account");
        ButtonPressHandler buttonPressHandler = new ButtonPressHandler();
        closeAccountButton.addActionListener(buttonPressHandler);

        denominationTextField = new JTextArea();
        denominationTextField.setEditable(false);       // User cannot edit this field


        optionsJComboBox = new JComboBox<String>(names);        // Setting up JComboBox
        //optionsJComboBox.setPreferredSize(new Dimension(200, 5));
        northBox.add(exchangeRateField);
        northBox.add(accountBalanceUsdField);
        northBox.add(accountBalanceSwdField);
        add(northBox);      // Adding components to the top
        middleBox.add(optionsJComboBox);
        middleBox.add(userInputField);
        middleBox.add(closeAccountButton);
        add(middleBox);    // Adding user input components to the center
        add(denominationTextField);

        optionsJComboBox.addItemListener(           // Determining which combo box option is selected
                new ItemListener() // anonymous inner class
                {
                    // handle JComboBox event
                    @Override
                    public void itemStateChanged(ItemEvent event) {
                        // determine whether item selected
                        if (event.getStateChange() == ItemEvent.SELECTED) {
                            comboBoxOption = optionsJComboBox.getSelectedIndex();  // Update the internal index
                        }
                    }
                }

        );


    }   // End of constructor

    /**
     * Private inner class which performs the action when user enters a number into the text box
     */
    private class TextFieldHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            try {
                String denominationCount = "";
                if (comboBoxOption == 0) {  // If choice is to initialize balance
                    // Parse for the double and use it to initialize the balance
                    assistant.initializeBalance(Double.parseDouble(event.getActionCommand()));

                } else if (comboBoxOption == 1) {   // If they are withdrawing SWD dollars
                    // Parse for the double and withdraw the amount and save the denomination string
                    denominationCount = assistant.withdrawSWD(Double.parseDouble(event.getActionCommand()));
                } else if (comboBoxOption == 2) {       // If they are setting the exchange rate
                    // Parse for the double and use it to set the exchange rate
                    CashierAssistant.setUSDtoSWDExchangeRate(Double.parseDouble(event.getActionCommand()));
                }


                // Updating the text fields
                accountBalanceUsdField.setText(String.format("Current balance: $%.2f USD", assistant.getBalance()));
                accountBalanceSwdField.setText(String.format("Current balance: $%.2f SWD dollars",
                        assistant.getBalance() * CashierAssistant.getUSDtoSWDExchangeRate()));
                exchangeRateField.setText(String.format("Current Exchange Rate: $%.2f SWD Dollars for every $1.00 USD",
                        CashierAssistant.getUSDtoSWDExchangeRate()));
                userInputField.setText("");     // Setting the input box to the empty string
                denominationTextField.setText(denominationCount);       // Displaying the denominations
                denominationTextField.setForeground(Color.BLACK);    // Making sure the color is black
            } catch (NumberFormatException e) {
                // Printing the message and changing the color to red
                denominationTextField.setText("Must enter only a number");
                denominationTextField.setForeground(Color.RED);
            } catch (Exception e){
                // Printing the message and changing the color to red
                denominationTextField.setText(e.getMessage());
                denominationTextField.setForeground(Color.RED);
            }

        }
    }

    /**
     * Private inner class which closes the account if the button is pressed
     */
    private class ButtonPressHandler implements ActionListener {
        /**
         * Closes the account
         * @param event the event to be processed
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            // Close the account and store the denominations as a string
            String denominationCount = assistant.closeAccount();

            // Updating the text fields
            accountBalanceUsdField.setText(String.format("Current balance: $%.2f USD", assistant.getBalance()));
            accountBalanceSwdField.setText(String.format("Current balance: $%.2f SWD dollars",
                    assistant.getBalance() * CashierAssistant.getUSDtoSWDExchangeRate()));
            denominationTextField.setText(denominationCount);       // Displaying the denominations
            denominationTextField.setForeground(Color.BLACK);    // Making sure it's black
        }
    }


}
