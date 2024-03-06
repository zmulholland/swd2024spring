/**
 * This class extends Aves and has a four-argument constructor
 *
 * @author Zack Mulholland
 */
public class Bird extends Aves {
    /**
     * Four-argument constructor that calls the superclass constructor to initialize the name and date of birth,
     * and initializes all other characteristics in Animal and Aves.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     */
    public Bird(String name, int month, int day, int year) {
        super(name, month, day, year, "worm", "tweets", "36 miles per hour", "Robin");
    }
}
