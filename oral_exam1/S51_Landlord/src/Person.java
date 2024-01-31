/**
 * Each person has a name (String)
 *
 * @author Zack Mulholland
 */
public class Person {
    /**
     * The name of the person
     */
    private String name;

    /**
     * One argument constructor which sets the name of the person
     *
     * @param name The name of the person
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * No-argument constructor which does nothing
     */
    public Person() {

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
     * Sets the name of the person
     *
     * @param name The name of the person
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the person
     *
     * @return The name of the person
     */
    public String toString() {
        return getName();
    }
}