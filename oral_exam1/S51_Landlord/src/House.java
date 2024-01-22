/**
 * This class _________________
 *
 * @author zmulholland
 */
public class House {
    /**
     * The area of the house, in square feet
     */
    private float area;

    /**
     * One-argument constructor
     *
     * @param area The area of the house, in square feet
     */
    public House(float area) {
        this.area = area;
    }

    /**
     * Returns a message saying how big the house is
     */
    public String toString() {
        return "I am a house, my area is " + area + "square feet";
    }
}
