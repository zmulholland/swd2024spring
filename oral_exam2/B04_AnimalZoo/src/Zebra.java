/**
 * This class extends Mammal and has a four-argument constructor
 *
 * @author Zack Mulholland
 */
public class Zebra extends Mammal {
    /**
     * Four-argument constructor that calls the superclass constructor to initialize the name and date of birth,
     * and initializes all other characteristics in Animal and Mammal.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     */
    public Zebra(String name, int month, int day, int year) {
        super(name, month, day, year, "grass", "brays",
                "40 miles per hour", "Africa");
    }
}
