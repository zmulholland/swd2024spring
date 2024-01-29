/**
 *
 *
 * @author Zack Mulholland
 */

public class LandlordDriver {
    /**
     * Main method which creates a landlord and prints its data
     * @param args
     */
    public static void main(String[] args) {
        Landlord landlord = new Landlord();

        SmallApartment apartment1 = new SmallApartment();
        apartment1.setDoor(new Door());
        apartment1.getDoor().setColor("white");
        apartment1.setPerson(new Person());
        apartment1.getPerson().setName("Jose");
        apartment1.setFloorNumber(1);
        landlord.getApartments().add(apartment1);

        SmallApartment apartment2 = new SmallApartment();
        apartment2.setDoor(new Door());
        apartment2.setPerson(new Person());
        apartment2.getPerson().setName("Joe");
        apartment2.setFloorNumber(2);
        landlord.getApartments().add(apartment2);
    }
}
