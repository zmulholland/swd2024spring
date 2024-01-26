/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.ArrayList;
public class Landlord extends Person {
    /**
     * List of apartments the landlord owns
     */
    private ArrayList<SmallApartment> apartments = new ArrayList<SmallApartment>();

    /**
     * Returns the list of aparments
     * @return the list of apartments
     */
    public ArrayList<SmallApartment> getApartments() {
        return apartments;
    }
}
