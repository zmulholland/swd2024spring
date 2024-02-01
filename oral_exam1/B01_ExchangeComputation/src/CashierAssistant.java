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
    private double USDtoSWDExchangeRate;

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
            this.USDtoSWDExchangeRate = exchangeRate;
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


    public void initializeBalance(double balance) {
        if (balance > 0) {
            this.customerBalanceUSD = (int) (balance * 100);
        } else {
            throw new IllegalArgumentException("Balance must be positive");
        }
    }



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


}
