import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LandlordJUnitTest {
    @Test
    void personAndLandlordDefaultConstructor() {
        Person person = new Person("John");
        Landlord landlord = new Landlord("Jane");
        assertEquals(person.getName(), "John");
        assertEquals(landlord.getName(), "Jane");
    }
}
