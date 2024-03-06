/**
 * This class extends Reptile and has a four-argument constructor
 *
 * @author Zack Mulholland
 */
public class Snake extends Reptile {
    /**
     * Four-argument constructor that calls the superclass constructor to initialize the name and date of birth,
     * and initializes all other characteristics in Animal and Reptile.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     */
    public Snake(String name, int month, int day, int year) {
        super(name, month, day, year, "rodent", "hiss", "black", "Boa constrictor");
    }
}
