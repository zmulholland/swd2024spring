/**
 *
 *
 * @author Zack Mulholland
 */
public class CashierDriver {
    public static void main(String[] args) {
        CashierAssistant customer = new CashierAssistant();
        System.out.println(customer.getBalance());

        customer.setUSDtoSWDExchangeRate(1.48);
        customer.withdrawSWD(846.42);
        customer.closeAccount();
    }
}
