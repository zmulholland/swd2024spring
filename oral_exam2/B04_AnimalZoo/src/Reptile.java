/**
 *
 *
 * @author Zack Mulholland
 */
public abstract class Reptile extends Animal {
    /**
     * Four-argument constructor that calls the superclass constructor to initialize the name and date of birth
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     */
    public Reptile(String name, int month, int day, int year) {
        super(name, month, day, year);
    }
}
