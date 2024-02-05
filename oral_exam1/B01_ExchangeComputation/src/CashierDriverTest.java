/**
 *
 *
 * @author Zack Mulholland
 */

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class CashierDriverTest {

    CashierAssistant customer = new CashierAssistant();
    @Test
    void testDefaultConstructor(){
        assertEquals(0, customer.getBalance());
    }

    @Test
    void testSettingExchangeRateInvalid(){
        Throwable exception = assertThrows(IllegalArgumentException.class,
                () -> CashierAssistant.setUSDtoSWDExchangeRate(-1.65));
        assertEquals("Exchange rate cannot be negative", exception.getMessage());
    }
}
