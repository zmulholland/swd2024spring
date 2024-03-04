/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.ArrayList;
public class AnimalZooDriver {

    /**
     * XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
     * @param args
     */
    public static void main(String[] args) {
        ArrayList<Animal> zoo = new ArrayList<Animal>();
        zoo.add(new Lion("Larry", 12, 30, 2005));
        zoo.add(new Zebra("Hareld", 3, 14, 2016));
        zoo.add(new Bird("Todd", 5, 1, 1999));
        zoo.add(new Snake("Coleman", 12, 10, 2001));

        for (Animal animal : zoo) {
            System.out.println(animal.feed());
        }
    }
}
