/**
 *
 *
 * @author Zack Mulholland
 */
public class House {
    /**
     * The area of the house, in square feet
     */
    private int area;

    /**
     * Returns the area of the house
     *
     * @return The area of the house
     */
    public int getArea() {
        return area;
    }

    /**
     * Sets the area of the house, making sure it is greater than or equal to zero
     *
     * @param area The area of the house
     */
    public void setArea(int area) {
        if (area >= 0) {
            this.area = area;
        }
    }

    /**
     * One-argument constructor, which also calls setArea
     *
     * @param area The area of the house, in square feet
     */
    public House(int area) {
        setArea(area);
    }

    /**
     * Returns a message displaying the area of the house
     *
     * @return A string stating the area of the house
     */
    public String toString() {
        return "I am a house, my area is " + getArea() + " square feet";
    }

    /**
     * The person in the house
     */
    Person person = new Person();

    /**
     * The door to the house
     */
    Door door = new Door();

    /**
     * Sets the color of the door, and it cannot be glass (transparent)
     *
     * @param color The color of the door
     */
    public void setDoorColor(String color) {
        if (color.equals("transparent")) {
            System.out.println("Door cannot be a glass door");
        } else {
            door.setColor(color);
        }
    }
}