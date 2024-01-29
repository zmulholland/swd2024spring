/**
 *
 *
 * @author Zack Mulholland
 */
public class SmallApartment extends House {
    /**
     * No-argument constructor
     * Sets the area to 500 square feet
     */
    public SmallApartment() {
        super(500);
    }

    /**
     * The floor the apartment is located
     */
    private int floorNumber;

    /**
     * Returns the floor number of the apartment
     *
     * @return The floor number of the apartment
     */
    public int getFloorNumber() {
        return floorNumber;
    }

    /**
     * Sets the floor number of the apartment
     *
     * @param floorNumber The floor number of the apartment
     */
    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    /**
     * Returns a message displaying the area of the apartment
     *
     * @return A string stating the area of the apartment
     */

    public String toString() {
        return "I am a small apartment, my area is " + getArea() + " square feet";
    }
}
