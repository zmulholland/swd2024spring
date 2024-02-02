/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.Scanner;
public class CashierAssistant {
    /**
     * No-argument constructor. Runs the program.
     */
    public CashierAssistant() {
        runAccount();
        Scanner scanner = new Scanner(System.in);
    }

    public void runAccount() {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        while (choice != 4) {
            System.out.print("1 = Specify Exchange Rate\n2 = Initialize Customer Balance\n3 = Withdraw SWD Dollars\n" +
                    "4 = Close Account\n");
            choice = scanner.nextInt();


            if (choice == 1) {
                // Set the exchange rate
                while (true) {
                    try {
                        System.out.print("Every $1.00 USD is worth SWD $");
                        setUSDtoSWDExchangeRate(scanner.nextDouble());
                        break;
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
            } else if (choice == 2) {
                // Initialize the account balance
                while (true) {
                    try {
                        System.out.print("Initial account balance (USD): $");
                        initializeBalance(scanner.nextDouble());
                        break;
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
            } else if (choice == 3) {
                // Withdraw USD Dollars
                while (true) {
                    try {
                        System.out.print("Withdraw SWD $");
                        withdrawSWD(scanner.nextDouble());
                        break;
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
            } else if (choice == 4) {
                closeAccount();
            }
        }
    }

    /**
     * The exchange rate between USD and SWD. This is represented as a double because it's just a rate
     */
    private static double USDtoSWDExchangeRate;

    /**
     * Returns the exchange rate
     * @return The exchange rate
     */
    public double getUSDtoSWDExchangeRate() {
        return USDtoSWDExchangeRate;
    }

    /**
     * Sets the exchange rate
     * @param exchangeRate The exchange rate set by the user
     */
    public void setUSDtoSWDExchangeRate(double exchangeRate) {
        if (exchangeRate > 0) {
            CashierAssistant.USDtoSWDExchangeRate = exchangeRate;
        } else {
            throw new IllegalArgumentException("Exchange rate cannot be negative");
        }
    }

    /**
     * The customer balance, in USD. This will be used to calculate the SWD balance.
     */
    private int customerBalanceUSD;

    /**
     * Returns the customer's balance
     *
     * @return The customer's balance
     */
    public double getBalance() {
        return customerBalanceUSD / 100.0;
    }

    /**
     * Initializes the customer's balance, must be positive
     *
     * @param balance The customer's balance
     */
    public void initializeBalance(double balance) {
        if (balance > 0) {
            customerBalanceUSD = (int) (balance * 100);
        } else {
            throw new IllegalArgumentException("Balance must be positive");
        }
    }

    /**
     * Converts the SWD withdraw amount to USD, updates the account balance, and calls displaySWDUnits
     * @param SWDAmount The amount to be withdrawn (as a double, so multiply by 100 to get the correct amount)
     */
    public void withdrawSWD(double SWDAmount) {
        if (SWDAmount > 0) {
            int SWDAmountAsInt = (int) (SWDAmount * 100);
            // Make sure balance is enough
            if (customerBalanceUSD * USDtoSWDExchangeRate > SWDAmountAsInt) {
                System.out.printf("Exchange rate is %f SWD dollars for every $1.00 US Dollar%n", USDtoSWDExchangeRate);
                int withdrawAmountUSD = (int) (SWDAmountAsInt / USDtoSWDExchangeRate);
                // Update the customer's balance
                customerBalanceUSD = customerBalanceUSD - withdrawAmountUSD;
                System.out.printf("New balance: $%.2f%n", customerBalanceUSD / 100.0);
                System.out.println("Must give out:");
                displaySWDUnits(SWDAmountAsInt);
            } else {
                throw new IllegalArgumentException("Not enough balance");
            }
        } else {
            throw new IllegalArgumentException("Must withdraw a positive amount");
        }
    }

    /**
     * Displays the correct bills and coins to give out for a certain SWD dollar amount
     * @param SWDAmount The amount to be given back
     */
    public void displaySWDUnits(int SWDAmount) {
        int[] SWDBills = new int[]{2500, 1000, 500, 100};
        int[] SWDCoins = new int[]{20, 8, 5, 1};

        // Use of integer division and modulus to find the bills, followed by the coins
        for (int bill : SWDBills) {
            if (SWDAmount / bill > 0) {
                System.out.printf("%d %d SWD Bills%n", SWDAmount / bill, bill / 100);
                SWDAmount = SWDAmount % bill;
            }
        }

        for (int coin : SWDCoins) {
            if (SWDAmount / coin > 0) {
                System.out.printf("%d %.2f SWD Coins%n", SWDAmount / coin, coin / 100.0);
                SWDAmount = SWDAmount % coin;
            }
        }
    }

    /**
     * Displays the remaining balance and calls displayUSDUnits
     */
    public void closeAccount() {
        System.out.printf("Balance: $%.2f USD%n", customerBalanceUSD / 100.0);
        displayUSDUnits(customerBalanceUSD);
        // Account has been closed so balance can be set to zero
        customerBalanceUSD = 0;
    }

    /**
     * Displays the amount of bills and coins to give back for a given USD amount
     * @param USDAmount The amount to be given back
     */
    public void displayUSDUnits(int USDAmount) {
        int[] USDBills = new int[]{2000, 1000, 500, 100};
        int[] USDCoins = new int[]{25, 10, 5, 1};
        String[] USDCoinNames = new String[]{"quarters", "dimes", "nickels", "pennies"};

        // Use of integer division and modulus to find the bills, followed by the coins
        for (int bill : USDBills) {
            if (USDAmount / bill > 0) {
                System.out.printf("%d %d dollar bills%n", USDAmount / bill, bill / 100);
                USDAmount = USDAmount % bill;
            }
        }

        for (int i = 0; i < USDCoins.length; ++i) {
            if (USDAmount / USDCoins[i] > 0) {
                System.out.printf("%d %s%n", USDAmount / USDCoins[i], USDCoinNames[i]);
                USDAmount = USDAmount % USDCoins[i];
            }
        }
    }


}
