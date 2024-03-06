/**
 * This abstract class extends Animal and has an eight-argument constructor,
 * two private instance variables, and three public methods
 *
 * @author Zack Mulholland
 */
public abstract class Aves extends Animal {
    /**
     * The top speed of the ave, whether in the air or on foot, in string format
     */
    private final String topSpeed;

    /**
     * The breed of the ave
     */
    private final String breed;

    /**
     * Eight-argument constructor that calls the superclass constructor to initialize the name, date of birth, diet, and
     * sound. Initializes topSpeed and breed.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     * @param diet What the animal eats
     * @param sound The sound the animal makes
     * @param topSpeed The fastest the animal can go, usually through the air but could be on foot
     * @param breed The breed of the animal
     */
    public Aves(String name, int month, int day, int year, String diet, String sound, String topSpeed, String breed) {
        super(name, month, day, year, diet, sound);
        this.topSpeed = topSpeed;
        this.breed = breed;
    }

    /**
     * Get method for topSpeed
     * @return The top speed of the ave in string format
     */
    public String getTopSpeed() {
        return topSpeed;
    }

    /**
     * Get method for breed
     * @return The ave's breed
     */
    public String getBreed() {
        return breed;
    }

    /**
     * Adds to the superclass toString with information of the top speed and breed
     * @return A string listing all the information of the animal
     */
    @Override
    public String toString() {
        return super.toString() + String.format("Top speed: %s%nBreed: %s%n",
                getTopSpeed(), getBreed());
    }
}
