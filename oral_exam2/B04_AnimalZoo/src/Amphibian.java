/**
 * This abstract class extends Animal and has an eight-argument constructor,
 * two private instance variables, and three public methods
 *
 * @author Zack Mulholland
 */
public abstract class Amphibian extends Animal {
    /**
     * The average lifespan of the amphibian, in string format
     */
    private String averageLifespan;
    /**
     * The amphibian's main predator
     */
    private String mainPredator;

    /**
     * Eight-argument constructor that calls the superclass constructor to initialize the name, date of birth, diet, and
     * sound. Initializes averageLifespan and mainPredator.
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     * @param diet What the animal eats
     * @param sound The sound the animal makes
     * @param averageLifespan The average lifespan of the animal, in string format
     * @param mainPredator The animal's main predator
     */
    public Amphibian(String name, int month, int day, int year, String diet, String sound,
                     String averageLifespan, String mainPredator) {
        super(name, month, day, year, diet, sound);
        this.averageLifespan = averageLifespan;
        this.mainPredator = mainPredator;
    }

    /**
     * Get method for averageLifespan
     * @return The average lifespan in string format
     */
    public String getAverageLifespan() {
        return averageLifespan;
    }

    /**
     * Get method for main predator
     * @return The amphibian's main predator
     */
    public String getMainPredator() {
        return mainPredator;
    }

    /**
     * Adds to the superclass toString with information of the average lifespan and main predator
     * @return A string listing all the information of the animal
     */
    @Override
    public String toString() {
        return super.toString() + String.format("Average lifespan: %s%nMain Predator: %s%n",
                getAverageLifespan(), getMainPredator());
    }
}
