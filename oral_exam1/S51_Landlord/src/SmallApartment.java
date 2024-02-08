/**
 * Extends House class. Contains a floor number (int).
 *
 * @author Zack Mulholland
 */
public class SmallApartment extends House {
    /**
     * One-argument constructor
     * Sets the area to 500 square feet and the floor number to the parameter
     * @param floorNumber The floor number of the apartment
     */
    public SmallApartment(int floorNumber) {
        super(500);
        this.floorNumber = floorNumber;
    }

    /**
     * No-argument constructor
     * Calls the one argument constructor with floor number 1
     */
    public SmallApartment() {
        this(1);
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
    @Override
    public String toString() {
        return "I am a small apartment, my area is " + getArea() + " square feet";
    }
}
