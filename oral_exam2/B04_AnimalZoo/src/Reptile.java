/**
 * This abstract class extends Animal and has an eight-argument constructor,
 * two private instance variables, and three public methods
 *
 * @author Zack Mulholland
 */
public abstract class Reptile extends Animal {
    /**
     * The color of the reptile
     */
    private final String color;

    /**
     * The breed of the reptile
     */
    private final String breed;

    /**
     * Eight-argument constructor that calls the superclass constructor to initialize the name, date of birth, diet, and
     * sound. Initializes color and breed.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     * @param diet What the animal eats
     * @param sound The sound the animal makes
     * @param color The color of the animal
     * @param breed The breed of the animal
     */
    public Reptile(String name, int month, int day, int year, String diet, String sound, String color, String breed) {
        super(name, month, day, year, diet, sound);
        this.color = color;
        this.breed = breed;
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
