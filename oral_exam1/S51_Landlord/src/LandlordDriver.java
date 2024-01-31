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
        // Creating a landlord and setting its name
        Landlord landlord = new Landlord("Zack");
        // Printing out the info/name of the landlord
        System.out.println("Landlord name: " + landlord.toString());

        // Creating a new apartment (default floor number 1)
        SmallApartment apartment1 = new SmallApartment();
        System.out.println(apartment1);
        // Creating a new white door in the house
        apartment1.setDoor(new Door("white"));
        // Setting the person to be Jose
        apartment1.setPerson(new Person("Jose"));
        // Adding the apartment to the array list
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

        for (SmallApartment apartment : landlord.getApartments()) {
            // Apartment info statement
            System.out.println(apartment);
            // Showing the floor number
            System.out.println("Floor number: " + apartment.getFloorNumber());
            // Checking the color of the door
            System.out.println("Door info: " + apartment.getDoorInfo());
            // Checking the name
            System.out.println("Person info: " + apartment.getPerson());
        }

    }
}
