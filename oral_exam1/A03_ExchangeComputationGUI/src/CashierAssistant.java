/**
 * Holds a static copy of the exchange rate between USD and SWD dollars. Holds a balance and contains methods to
 * update the balance, withdraw SWD dollars, determine which bills/coins to give back, and close the account
 *
 * @author Zack Mulholland
 */

public class CashierAssistant {
    /**
     * No-argument constructor. Initializes the balance to 0.
     */
    public CashierAssistant() {
        initializeBalance(0);
    }

    /**
     * The exchange rate between USD and SWD. This is represented as a double because it's just a rate
     */
    private static double USDtoSWDExchangeRate;

    /**
     * Returns the exchange rate
     * @return The exchange rate
     */
    public static double getUSDtoSWDExchangeRate() {
        return USDtoSWDExchangeRate;
    }

    /**
     * Sets the exchange rate
     * @param exchangeRate The exchange rate set by the user
     */
    public static void setUSDtoSWDExchangeRate(double exchangeRate) {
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
        if (balance >= 0) {
            customerBalanceUSD = (int) Math.round(balance * 100);
        } else {
            throw new IllegalArgumentException("Balance must be positive");
        }
    }

    /**
     * Converts the SWD withdraw amount to USD, updates the account balance, and calls displaySWDUnits
     * @param SWDAmount The amount to be withdrawn (as a double, so multiply by 100 to get the correct amount)
     */
    public String withdrawSWD(double SWDAmount) {
        if (SWDAmount > 0) {
            String string;  // String to return the denominations
            int SWDAmountAsInt = (int) Math.round(SWDAmount * 100);
            // Make sure balance is enough
            if (customerBalanceUSD * USDtoSWDExchangeRate >= SWDAmountAsInt) {
                System.out.printf("Exchange rate is %f SWD dollars for every $1.00 US Dollar%n", USDtoSWDExchangeRate);
                int withdrawAmountUSD = (int)Math.round(SWDAmountAsInt / USDtoSWDExchangeRate);
                // Update the customer's balance
                customerBalanceUSD = customerBalanceUSD - withdrawAmountUSD;
                string  = "Must give out:\n";         // Update the string
                string += displaySWDUnits(SWDAmountAsInt);       // Get the denominations
                return string;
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
     * @return String Message displaying how much of each denomination to give back
     */
    public String displaySWDUnits(int SWDAmount) {
        String string = "";
        int[] SWDBills = new int[]{2500, 1000, 500, 100};
        int[] SWDCoins = new int[]{20, 8, 5, 1};

        // Use of integer division and modulus to find the bills, followed by the coins
        for (int bill : SWDBills) {
            if (SWDAmount / bill > 0) {
                string += String.format("%d %d SWD Bills%n", SWDAmount / bill, bill / 100);
                SWDAmount = SWDAmount % bill;
            }
        }

        for (int coin : SWDCoins) {
            if (SWDAmount / coin > 0) {
                string += String.format("%d %.2f SWD Coins%n", SWDAmount / coin, coin / 100.0);
                SWDAmount = SWDAmount % coin;
            }
        }

        return string;
    }

    /**
     * Displays the remaining balance and calls displayUSDUnits
     * @return String the string of denominations to give back
     */
    public String closeAccount() {
        String string = String.format("Balance: $%.2f USD%nMust give out:%n", customerBalanceUSD / 100.0);
        string += displayUSDUnits(customerBalanceUSD);
        // Account has been closed so balance can be set to zero
        customerBalanceUSD = 0;

        return string;
    }

    /**
     * Displays the amount of bills and coins to give back for a given USD amount
     * @param USDAmount The amount to be given back
     * @return String the string of denominations to give back
     */
    public String displayUSDUnits(int USDAmount) {
        String string = "";
        int[] USDBills = new int[]{2000, 1000, 500, 100};
        int[] USDCoins = new int[]{25, 10, 5, 1};
        String[] USDCoinNames = new String[]{"quarters", "dimes", "nickels", "pennies"};

        // Use of integer division and modulus to find the bills, followed by the coins
        for (int bill : USDBills) {
            if (USDAmount / bill > 0) {
                string += String.format("%d %d dollar bills%n", USDAmount / bill, bill / 100);
                USDAmount = USDAmount % bill;
            }
        }

        for (int i = 0; i < USDCoins.length; ++i) {
            if (USDAmount / USDCoins[i] > 0) {
                string += String.format("%d %s%n", USDAmount / USDCoins[i], USDCoinNames[i]);
                USDAmount = USDAmount % USDCoins[i];
            }
        }

        return string;
    }


}
