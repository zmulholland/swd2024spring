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
     * One-argument constructor
     *
     * @param area The area of the house, in square feet
     */
    public House(int area) {
        this.area = area;
    }

    /**
     * Returns a message displaying the area of the house
     *
     * @return A string stating the area of the house
     */
    public String toString() {
        return "I am a house, my area is " + area + " square feet";
    }

    /**
     * The person in the house
     */
    Person person = new Person();
}