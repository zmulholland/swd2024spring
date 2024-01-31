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

        // Creating a new apartment
        SmallApartment apartment1 = new SmallApartment();
        // Creating a new white door in the house
        apartment1.setDoor(new Door("white"));
        // Checking the color of the door
        System.out.println("Door info: " + apartment1.getDoor().toString());
        // Setting the person to be Bob
        apartment1.setPerson(new Person("Bob"));
        // Checking the name
        System.out.println("Person info: " + apartment1.getPerson().toString());
        // Changing the person's name to Jose
        apartment1.setPerson(new Person("Jose"));
        // Checking the person has changed
        System.out.println("New person info: " + apartment1.getPerson().toString());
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

    }
}
