/**
 * This file contains all the JUnit tests for the CashierAssistant class
 * It tests all methods and exceptions that are testable
 *
 * @author Zack Mulholland
 */

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class CashierAssistantJUnitTest {

    @Test
    void defaultConstructor(){
        CashierAssistant customer = new CashierAssistant();
        assertEquals(0, customer.getBalance());
    }

    @Test
    void settingExchangeRateInvalid() {
        CashierAssistant customer = new CashierAssistant();
        assertThrows(IllegalArgumentException.class, () -> CashierAssistant.setUSDtoSWDExchangeRate(-1.65));
    }

    @Test
    void validExchangeRate() {
        CashierAssistant.setUSDtoSWDExchangeRate(1.56);
        assertEquals(CashierAssistant.getUSDtoSWDExchangeRate(), 1.56);
    }

    @Test
    void invalidBalance() {
        CashierAssistant customer = new CashierAssistant();
        assertThrows(IllegalArgumentException.class, () -> customer.initializeBalance(-100.01));
    }

    @Test
    void validBalance() {
        CashierAssistant customer = new CashierAssistant();
        customer.initializeBalance(1048.31);
        assertEquals(customer.getBalance(), 1048.31);
    }

    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"-100","2000"})
    void invalidWithdrawAmount(double withdrawAmount) {
        CashierAssistant customer = new CashierAssistant();
        CashierAssistant.setUSDtoSWDExchangeRate(1.56);
        customer.initializeBalance(1048.31);
        assertThrows(IllegalArgumentException.class, () -> customer.withdrawSWD(withdrawAmount));
    }

    @Test
    void validWithdraw() {
        CashierAssistant customer = new CashierAssistant();
        CashierAssistant.setUSDtoSWDExchangeRate(1.56);
        customer.initializeBalance(1048.31);
        // This withdraw is valid
        // Should withdraw 545.23 / 1.56 = 349.51 (rounded) SWD dollars
        customer.withdrawSWD(545.23);
        // Remaining balance should be 1048.31 - 349.51 = 698.80
        assertEquals(customer.getBalance(), 698.80);
    }

    @Test
    void closingAccount() {
        CashierAssistant customer = new CashierAssistant();
        CashierAssistant.setUSDtoSWDExchangeRate(1.56);
        customer.initializeBalance(1048.31);
        assertEquals(customer.getBalance(), 1048.31);
        customer.closeAccount();
        assertEquals(customer.getBalance(), 0);
    }

}
