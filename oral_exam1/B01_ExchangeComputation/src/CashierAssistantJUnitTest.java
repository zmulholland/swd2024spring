/**
 *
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

    CashierAssistant customer = new CashierAssistant();
    @Test
    void defaultConstructor(){
        assertEquals(0, customer.getBalance());
    }

    @Test
    void settingExchangeRateInvalid() {
        assertThrows(IllegalArgumentException.class, () -> CashierAssistant.setUSDtoSWDExchangeRate(-1.65));
    }

    @Test
    void validExchangeRate() {
        CashierAssistant.setUSDtoSWDExchangeRate(1.56);
        assertEquals(CashierAssistant.getUSDtoSWDExchangeRate(), 1.56);
    }

    @Test
    void invalidBalance() {
        assertThrows(IllegalArgumentException.class, () -> customer.initializeBalance(-100.01));
    }

    @Test
    void validBalance() {
        customer.initializeBalance(1048.31);
        assertEquals(customer.getBalance(), 1048.31);
    }

    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"-100","2000"})
    void invalidWithdrawAmount(double withdrawAmount) {
        assertThrows(IllegalArgumentException.class, () -> customer.withdrawSWD(withdrawAmount));
    }

}
