/**
 *
 *
 * @author Zack Mulholland
 */
public class Door {
    /**
     * The color of the door
     * Default is brown
     */
    private String color = "brown";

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
     * Returns a message stating the color of the door
     *
     * @return A message stating the color of the door
     */
    public String toString() {
        return "I am a " + getColor() + " door";
    }
}
