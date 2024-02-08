/**
 * Each person has a name (String)
 *
 * @author Zack Mulholland
 */
public class Person {
    /**
     * The name of the person. Cannot be changed
     */
    private final String name;

    /**
     * One argument constructor which sets the name of the person
     *
     * @param name The name of the person
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the person
     *
     * @return The name of the person
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the name of the person
     *
     * @return The name of the person
     */
    @Override
    public String toString() {
        return getName();
    }
}