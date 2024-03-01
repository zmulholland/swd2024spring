/**
 *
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
     * Four-argument constructor that calls the superclass constructor to initialize the name and date of birth
     * @param name The animal's name
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     */
    public Amphibian(String name, int month, int day, int year) {
        super(name, month, day, year);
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
}
