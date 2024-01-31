/**
 * Contains a color (string)
 *
 * @author Zack Mulholland
 */
public class Door {
    /**
     * The color of the door
     */
    private String color;

    /**
     * Returns the color of the door
     *
     * @return The color of the door
     */
    public String getColor() {
        return color;
    }

    /**
     * Sets the color of the door
     *
     * @param color The color of the door
     */
    public void setColor(String color) {
        this.color = color;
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
    public String toString() {
        return "I am a " + getColor() + " door";
    }
}
