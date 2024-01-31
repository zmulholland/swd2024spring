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
        Landlord landlord = new Landlord("Zack");

        SmallApartment apartment1 = new SmallApartment();
        apartment1.setDoor(new Door("white"));
        apartment1.setPerson(new Person("Bob"));
        apartment1.getPerson().setName("Jose");
        landlord.getApartments().add(apartment1);

        SmallApartment apartment2 = new SmallApartment(2);
        apartment2.setDoor(new Door());
        apartment2.setPerson(new Person("Joe"));
        landlord.getApartments().add(apartment2);

        SmallApartment apartment3 = new SmallApartment();
        try {
            apartment3.setDoor(new Door("transparent"));
        } catch (Exception e) {
            System.out.println("Door cannot be glass");
        }
        apartment3.setDoor(new Door("black"));
        apartment3.setPerson(new Person("Ana"));
        landlord.getApartments().add(apartment3);

    }
}
