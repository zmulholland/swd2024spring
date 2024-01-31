/**
 * Driver class for the S51_Landlord package. Creates a landlord and stores 3 apartments for the landlord,
 * and displays all the data of the apartments.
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
        System.out.println("Landlord name: " + landlord);

        // Creating a new apartment (default floor number 1)
        SmallApartment apartment1 = new SmallApartment();
        // Creating a new white door in the house
        apartment1.setDoor(new Door("white"));
        // Setting the person to be Jose
        apartment1.setPerson(new Person("Jose"));
        // Adding the apartment to the array list
        landlord.getApartments().add(apartment1);

        // Creating a new apartment (floor number 2)
        SmallApartment apartment2 = new SmallApartment(2);
        // Creating a new door (default color brown)
        apartment2.setDoor(new Door());
        // Adding Joe to it
        apartment2.setPerson(new Person("Joe"));
        // Adding the apartment to the arrayList
        landlord.getApartments().add(apartment2);

        // Adding a new apartment (starting at floor number 1)
        SmallApartment apartment3 = new SmallApartment();
        // Trying to set a door to be transparent (glass). This should be caught by the House class and an error should
        // be thrown
        try {
            apartment3.setDoor(new Door("transparent"));
        } catch (Exception e) {
            System.out.println("Door cannot be glass");
        }
        // Now setting the door to be black
        apartment3.setDoor(new Door("black"));
        // Adding Ana to it
        apartment3.setPerson(new Person("Ana"));
        // Now setting the floor number to 3
        apartment3.setFloorNumber(3);
        // Adding the apartment to the arrayList
        landlord.getApartments().add(apartment3);

        for (SmallApartment apartment : landlord.getApartments()) {
            System.out.println("\nApartment:");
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
