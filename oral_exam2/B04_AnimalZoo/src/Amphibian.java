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
