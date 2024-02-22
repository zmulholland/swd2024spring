/**
 * Contains an area (int), Person, and Door
 * Makes sure that the door color cannot be transparent (glass door). Throws and error if so.
 *
 * @author Zack Mulholland
 */
public class House {
    /**
     * The area of the house, in square feet
     */
    private int area;

    /**
     * One-argument constructor, which also calls setArea
     *
     * @param area The area of the house, in square feet
     */
    public House(int area) {
        if (area >= 0) {
            this.area = area;
        } else {
            throw new IllegalArgumentException("Area cannot be negative");
        };
    }

    /**
     * No-argument constructor which sets the area to 500
     */
    public House() {
        this.area = 500;
    }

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
        } else {
            throw new IllegalArgumentException("Area cannot be negative");
        }
    }

    /**
     * Returns a message displaying the area of the house
     *
     * @return A string stating the area of the house
     */
    @Override
    public String toString() {
        return "I am a house, my area is " + getArea() + " square feet";
    }

    /**
     * The person in the house
     */
    Person person;

    /**
     * Returns the person in the house
     *
     * @return The person in the house
     */
    public String getPerson() {
        return person.getName();
    }

    /**
     * Sets the person in the house
     *
     * @param person The person in the house
     */
    public void setPerson(Person person) {
        this.person = person;
    }

    /**
     * The door to the house
     */
    Door door;

    /**
     * Returns the door to the house
     *
     * @return The door to the house
     */
    public Door getDoor() {
        return door;
    }

    /**
     * Sets the door of the house, the door cannot be glass (throws an exception if so)
     *
     * @param door
     */
    public void setDoor(Door door) {
        if (door.getColor().equals("transparent")) {
            throw new IllegalArgumentException("Cannot have a glass door");
        } else {
            this.door = door;
        }
    }
}