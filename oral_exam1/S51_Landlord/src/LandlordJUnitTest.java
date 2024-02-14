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
        assertEquals(person.toString(), "John");
        assertEquals(landlord.toString(), "Jane");
    }

    @Test
    void houseAndSmallApartmentDefaultConstructor() {
        House house = new House();
        SmallApartment smallApartment = new SmallApartment();
        assertEquals(house.getArea(), 500);
        assertEquals(smallApartment.getArea(), 500);
        assertEquals(smallApartment.getFloorNumber(), 1);
    }

    @Test
    void invalidHouseArea() {
        House house = new House();
        assertThrows(IllegalArgumentException.class, () -> house.setArea(-50));
    }

    @Test
    void validHouseArea() {
        House house = new House();
        house.setArea(750);
        assertEquals(house.getArea(), 750);
    }

    @Test
    void houseConstructorWithArea() {
        House house = new House(300);
        assertEquals(house.getArea(), 300);
    }

    @Test
    void floorNumberSetter() {
        SmallApartment smallApartment = new SmallApartment();
        smallApartment.setFloorNumber(8);
        assertEquals(smallApartment.getFloorNumber(), 8);
    }

    @Test
    void smallApartmentConstructorWithFloorNumber() {
        SmallApartment smallApartment = new SmallApartment(5);
        assertEquals(smallApartment.getFloorNumber(), 5);
    }

    @Test
    void houseToString() {
        House house = new House(300);
        SmallApartment smallApartment = new SmallApartment(2);
        assertEquals(house.toString(), "I am a house, my area is 300 square feet");
        assertEquals(smallApartment.toString(), "I am a small apartment, my area is 500 square feet");
    }

    @Test
    void invalidDoorColor() {
        House house = new House();
        assertThrows(IllegalArgumentException.class, () -> house.setDoor(new Door("transparent")));
    }

    @Test
    void validDoorColorAndDoorDefaultConstructorAndToString() {
        House house = new House();
        Door door = new Door();
        house.setDoor(door);
        assertEquals(house.getDoor(), door);
        assertEquals(door.toString(), "I am a brown door");
        Door door2 = new Door("black");
        assertEquals(door2.toString(), "I am a black door");
    }
}
