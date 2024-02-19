/**
 * Driver class for CashierAssistant. Creates a CashierAssistant object and allows the user to initialize the balance,
 * set the exchange rate, and withdraw an amount, and uses a scanner to allow that. Error checks each step for invalid
 * inputs
 *
 * @author Zack Mulholland
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class CashierAssistantDriver {
    /**
     * Main method which creates a CashierAssistant object and allows the user to initialize the balance, set the
     * exchange rate, and withdraw SWD dollars, in that order. Then closes the account.
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CashierAssistant myCustomer = new CashierAssistant();
        // Initialize the balance
        while (true) {
            // Verify that a valid balance has been entered
            try {
                System.out.print("Enter initial balance (USD): $");
                myCustomer.initializeBalance(scanner.nextDouble());
                System.out.printf("Your balance is $%.2f%n", myCustomer.getBalance());
                break;
            } catch (InputMismatchException e) {
                System.out.print("Not a number\n");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        // Set the exchange rate
        while (true) {
            try {
                System.out.print("SWD to USD exchange rate: 1 US Dollar equals SWD$");
                myCustomer.setUSDtoSWDExchangeRate(scanner.nextDouble());
                break;
            } catch (InputMismatchException e) {
                System.out.print("Not a number\n");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        // Withdraw SWD dollars
        while (true) {
            try {
                System.out.print("Please enter SWD withdraw amount: SWD$");
                myCustomer.withdrawSWD(scanner.nextDouble());
                break;
            } catch (InputMismatchException e) {
                System.out.print("Not a number\n");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        // Close the account
        myCustomer.closeAccount();
    }
}
