/**
 *
 *
 * @author Zack Mulholland
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.Scanner;
public class Fisherman {
    /**
     * ArrayBlockingQueue to hold the fish
     */
    private final ArrayBlockingQueue<Integer> buffer;

    public Fisherman() throws FileNotFoundException {
        buffer = new ArrayBlockingQueue<Integer>(10); // Capacity of 10
        readFile();         // Read the file
    }

    private void readFile() throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("fish_data.csv"));
        scanner.useDelimiter(",");

        String fishType, defects;
        int weight, length;

        while(scanner.hasNext()) {
            fishType = scanner.next();
            weight = scanner.nextInt();
            length = scanner.nextInt();
            defects = scanner.next();
        }

    }
}
