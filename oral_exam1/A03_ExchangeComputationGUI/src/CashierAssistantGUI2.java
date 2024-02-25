/**
 * Contains the GUI for CashierAssistant. A no-argument constructor initializes the JTextFields,
 * JButton, and JTextArea, and the user's input boxes, the "close account" button.
 *
 * @author Zack Mulholland
 */

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.Box;

public class CashierAssistantGUI2 extends JFrame {
    /**
     * Private final JTextField that will display the exchange rate
     */
    private final JTextField exchangeRateField;  // Text field for the exchange rate

    /**
     * Input box for the user to change the exchangeRate
     */
    private final JTextField exchangeRateInput;

    /**
     * Private final JTextField that will display the account balance in USD
     */
    private final JTextField accountBalanceUsdField; // Text field for the balance of the account in USD

    /**
     * Prompts the user to update the balance
     */
    private final JTextField promptForUpdatingBalance;

    /**
     * Prompts the user to update the exchange rate
     */
    private final JTextField promptForSettingExchangeRate;

    /**
     * Prompts the user to withdraw SWD dollars
     */
    private final JTextField promptForWithdrawingSWD;

    /**
     * The input box for the setting the balance
     */
    private final JTextField balanceUSDInput;

    /**
     * The input box for withdrawing SWD
     */
    private final JTextField withdrawAmountInput;
    /**
     * Private final JTextField that will display the account balance in SWD Dollars
     */
    private final JTextField accountBalanceSwdField; // Text field for the balance of the account in SWD dollars

    /**
     * Private final JTextField that will display the denominations to give back
     */
    private final JTextArea denominationTextField;

    /**
     * Button for the user to close the account
     */
    private final JButton closeAccountButton;

    /**
     * The CashierAssistant object that this class operates on
     */
    private CashierAssistant assistant;         // The object that the GUI runs on

    /**
     * No-argument constructor, which initializes all variables and sets all handlers and layouts
     */
    public CashierAssistantGUI2() {
        super("Exchange Computation Tool");
        setLayout(new GridLayout(2, 1));
        assistant = new CashierAssistant();     // Creating a new CashierAssistant object
        assistant.setUSDtoSWDExchangeRate(1.00);    // Initializing the exchange rate
        Box northBox = Box.createVerticalBox();   // vertical box for the top components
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
        TextFieldHandler textBoxHandler = new TextFieldHandler();   // Handler for the upcoming text boxes

        // All the boxes for user input
        exchangeRateInput = new JTextField();
        balanceUSDInput = new JTextField();
        withdrawAmountInput = new JTextField();
        // Adding the handler to it
        exchangeRateInput.addActionListener(textBoxHandler);
        balanceUSDInput.addActionListener(textBoxHandler);
        withdrawAmountInput.addActionListener(textBoxHandler);

        // All the prompting boxes
        promptForUpdatingBalance = new JTextField("Enter new balance below:");
        promptForUpdatingBalance.setEditable(false);
        promptForSettingExchangeRate = new JTextField("Enter new exchange rate below:");
        promptForSettingExchangeRate.setEditable(false);
        promptForWithdrawingSWD = new JTextField("Enter SWD withdraw amount below:");
        promptForWithdrawingSWD.setEditable(false);

        // Creating the JButton and adding its handler
        closeAccountButton = new JButton("Close Account");
        ButtonPressHandler buttonPressHandler = new ButtonPressHandler();
        closeAccountButton.addActionListener(buttonPressHandler);

        denominationTextField = new JTextArea();
        denominationTextField.setEditable(false);       // User cannot edit this field


        // Adding everything to be displayed
        northBox.add(exchangeRateField);
        northBox.add(accountBalanceUsdField);
        northBox.add(accountBalanceSwdField);
        northBox.add(promptForSettingExchangeRate);
        northBox.add(exchangeRateInput);
        northBox.add(promptForUpdatingBalance);
        northBox.add(balanceUSDInput);
        northBox.add(promptForWithdrawingSWD);
        northBox.add(withdrawAmountInput);
        northBox.add(closeAccountButton);
        add(northBox);      // Adding components to the top
        add(denominationTextField);
    }   // End of constructor

    /**
     * Private inner class which performs the action when user enters a number into a text box
     */
    private class TextFieldHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            try {
                String denominationCount = "";
                if (event.getSource() == balanceUSDInput) {  // If choice is to initialize balance
                    // Parse for the double and use it to initialize the balance
                    assistant.initializeBalance(Double.parseDouble(event.getActionCommand()));

                } else if (event.getSource() == withdrawAmountInput) {   // If they are withdrawing SWD dollars
                    // Parse for the double and withdraw the amount and save the denomination string
                    denominationCount = assistant.withdrawSWD(Double.parseDouble(event.getActionCommand()));
                } else if (event.getSource() == exchangeRateInput) {       // If they are setting the exchange rate
                    // Parse for the double and use it to set the exchange rate
                    CashierAssistant.setUSDtoSWDExchangeRate(Double.parseDouble(event.getActionCommand()));
                }


                // Updating the text fields
                accountBalanceUsdField.setText(String.format("Current balance: $%.2f USD", assistant.getBalance()));
                accountBalanceSwdField.setText(String.format("Current balance: $%.2f SWD dollars",
                        assistant.getBalance() * CashierAssistant.getUSDtoSWDExchangeRate()));
                exchangeRateField.setText(String.format("Current Exchange Rate: $%.2f SWD Dollars for every $1.00 USD",
                        CashierAssistant.getUSDtoSWDExchangeRate()));
                // Setting the input boxes to the empty string
                balanceUSDInput.setText("");
                withdrawAmountInput.setText("");
                exchangeRateInput.setText("");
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
