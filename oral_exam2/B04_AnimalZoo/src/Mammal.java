/**
 * This abstract class extends Animal and has an eight-argument constructor,
 * two private instance variables, and three public methods
 *
 * @author Zack Mulholland
 */
public abstract class Mammal extends Animal {
    /**
     * The top speed of the animal in string format
     */
    private final String topSpeed;

    /**
     * The continent or ocean with the highest population of this mammal
     */
    private final String mostAbundantContinent;

    /**
     * Eight-argument constructor that calls the superclass constructor to initialize name, date of birth, diet,
     * and sound. Initializes topSpeed and mostAbundantContinent.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     * @param diet What the animal eats
     * @param sound The sound the animal makes when tendered to
     * @param topSpeed The fastest the animal goes, whether on foot, in the air, or in water
     * @param mostAbundantContinent The continent the animal is most commonly found on
     */
    public Mammal(String name, int month, int day, int year,
                  String diet, String sound, String topSpeed, String mostAbundantContinent) {
        super(name, month, day, year, diet, sound);
        this.topSpeed = topSpeed;
        this.mostAbundantContinent = mostAbundantContinent;
    }

    /**
     * Get method for topSpeed
     * @return The mammal's top speed, whether it be on land, in water, or in the air. This is in the form of a string.
     */
    public String getTopSpeed() {
        return topSpeed;
    }

    /**
     * Get method for mostAbundantContinent
     * @return The mammal's most abundant continent (or ocean)
     */
    public String getMostAbundantContinent() {
        return mostAbundantContinent;
    }

    /**
     * Adds to the superclass toString with information of the top speed and most abundant continent
     * @return A string listing all the information of the animal
     */
    @Override
    public String toString() {
        return super.toString() + String.format("Top speed: %s%nMost abundant continent: %s%n",
                getTopSpeed(), getMostAbundantContinent());
    }
}
