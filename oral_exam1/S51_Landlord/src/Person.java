/**
 *
 *
 * @author Zack Mulholland
 */
public class Person {
    /**
     * The name of the person
     */
    private String name;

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