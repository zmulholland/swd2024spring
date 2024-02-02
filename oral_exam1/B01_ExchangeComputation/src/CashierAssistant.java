/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.Scanner;
public class CashierAssistant {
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
            this.customerBalanceUSD = (int) (balance * 100);
        } else {
            throw new IllegalArgumentException("Balance must be positive");
        }
    }


    /**
     * No-argument constructor. Sets the initial balance of the account
     */
    public CashierAssistant() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Initial account balance (USD): $");
                initializeBalance(scanner.nextDouble());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    public void withdrawSWD(double SWDAmount) {
        int SWDAmountAsInt = (int)(SWDAmount * 100);
        // Make sure balance is enough
        if (customerBalanceUSD * USDtoSWDExchangeRate > SWDAmountAsInt) {
            int withdrawAmountUSD = (int)(SWDAmountAsInt / USDtoSWDExchangeRate);
            // Update the customer's balance
            customerBalanceUSD = customerBalanceUSD - withdrawAmountUSD;
            displaySWDUnits(SWDAmountAsInt);
        } else {
            throw new IllegalArgumentException("Not enough balance");
        }
    }

    public void displaySWDUnits(int SWDAmount) {
        int[] SWDBills = new int[]{2500, 1000, 500, 100};
        int[] SWDCoins = new int[]{20, 8, 5, 1};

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


}
