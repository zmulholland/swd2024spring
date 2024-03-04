/**
 *
 *
 * @author Zack Mulholland
 */
public abstract class Reptile extends Animal {
    /**
     * The color of the reptile
     */
    protected String color;

    /**
     * The breed of the reptile
     */
    protected String breed;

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

    /**
     * Get method for color
     * @return The reptile's color
     */
    public String getColor() {
        return color;
    }

    /**
     * Get method for breed
     * @return The reptile's breed
     */
    public String getBreed() {
        return breed;
    }

    /**
     * Adds to the superclass toString with information of the color and breed
     * @return A string listing all the information of the animal
     */
    @Override
    public String toString() {
        return super.toString() + String.format("Color: %s%nBreed: %s%n",
                getColor(), getBreed());
    }
}
