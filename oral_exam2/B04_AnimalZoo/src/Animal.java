/**
 * This abstract class has a six-argument constructor, four private instance variables, and six public methods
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
    private final String diet;
    /**
     * The sound an animal makes when tendered for
     */
    private final String sound;

    /**
     * Six-argument constructor which initializes the name, date of birth, diet, and sound.
     * Checks to make sure the birthday is valid.
     * @param name The name of the animal
     * @param month The birth month
     * @param day The day of the month the animal was born
     * @param year The birth year
     * @param diet What the animal eats
     * @param sound The sound the animal makes when tendered to
     */
    public Animal(String name, int month, int day, int year, String diet, String sound) {
        if (month > 0 && month < 13 && day < 32 && day > 0 && year < 2025 && year > 1800) {
            this.name = name;
            this.dateOfBirth = String.format("%02d/%02d/%d", month, day, year);
            this.diet = diet;
            this.sound = sound;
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
     * Get method for sound
     * @return The sound the animal makes
     */
    public String getSound() {
        return sound;
    }

    /**
     * Feeds the animal and returns its info
     * @return A message displaying the animal's name, type, what it eats and the sound it makes
     */
    public String feed() {
        return String.format("%s the %s eats a %s and then %s", getName(), getClass().getName(), getDiet(), getSound());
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

    /**
     * Returns a string of the animal's characteristics
     * @return A string containing a list of the animal's characteristics
     */
    @Override
    public String toString() {
        return String.format("Animal information:%nName: %s%nType: %s%nClass: %s%nDate of birth: %s%n" +
                "Diet: %s%nSound when tendered to: %s%n", getName(), getClass().getName(),
                getClass().getSuperclass().getName(), getDateOfBirth(), getDiet(), getSound());
    }
}
