/**
 *
 *
 * @author Zack Mulholland
 */
public abstract class Animal {
    /**
     * The name of the animal
     */
    private final String name;
    /**
     * The animal's birthday, typically in format MM/DD/YYYY
     */
    private final String dateOfBirth;
    /**
     * The food an animal is fed
     */
    protected String diet;
    /**
     * The sound an animal makes when tendered for
     */
    protected String sound;

    /**
     * Four-argument constructor which initializes the name and date of birth. Checks to make sure the birthday is valid
     * @param name The name of the animal
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     */
    public Animal(String name, int month, int day, int year) throws IllegalArgumentException {
        if (month > 0 && month < 13 && day < 32 && day > 0 && year < 2025) {
            this.name = name;
            this.dateOfBirth = String.format("%02d/%02d/%d", month, day, year);
        } else {
            throw new IllegalArgumentException("Invalid birthday");
        }
    }

    /**
     * Get method for diet
     * @return The diet of what the animal eats
     */
    public String getDiet() {
        return diet;
    }

    /**
     * Feeds the animal and returns its sound
     * @return The animal's sound
     */
    public String feed() {
        return String.format("%s the %s eats a %s and then %s", name, getClass().getName(), diet, sound);
    }

    /**
     * Get method for dateOfBirth
     * @return The animal's birthday
     */
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Get method for name
     * @return The animal's name
     */
    public String getName() {
        return name;
    }
}
