/**
 * Contains a color (string)
 *
 * @author Zack Mulholland
 */
public class Door {
    /**
     * The color of the door. Cannot be changed.
     */
    private final String color;

    /**
     * Returns the color of the door
     *
     * @return The color of the door
     */
    public String getColor() {
        return color;
    }

    /**
     * One-argument constructor that sets the color of the door
     *
     * @param color The color of the door
     */
    public Door(String color) {
        this.color = color;
    }

    /**
     * No-argument constructor, which calls the one-argument constructor with the default color brown
     */
    public Door() {
        this("brown");
    }

    /**
     * Returns a message stating the color of the door
     *
     * @return A message stating the color of the door
     */
    @Override
    public String toString() {
        return "I am a " + getColor() + " door";
    }
}
