/**
 * Extends person class. Contains an ArrayList of SmallApartments
 *
 * @author Zack Mulholland
 */

import java.util.ArrayList;
public class Landlord extends Person {
    /**
     * One-argument constructor which sets the name of the Landlord
     *
     * @param name The name of the landlord
     */
    public Landlord(String name) {
        super(name);
    }

    /**
     * List of apartments the landlord owns
     */
    private ArrayList<SmallApartment> apartments = new ArrayList<SmallApartment>();

    /**
     * Returns the list of apartments
     *
     * @return the list of apartments
     */
    public ArrayList<SmallApartment> getApartments() {
        return apartments;
    }
}
