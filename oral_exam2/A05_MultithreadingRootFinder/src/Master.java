/**
 * Contains a two-argument constructor and one public method.
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Master implements Runnable {
    /**
     * Random number generator for the polynomials
     */
    private static final SecureRandom generator = new SecureRandom();

    /**
     * Shared circular buffer for the inputs
     */
    private final BlockingBuffer sharedInputBuffer;

    /**
     * Shared output buffer for the solutions to the polynomials
     */
    private final BlockingBuffer sharedOutputBuffer;

    /**
     * Two-argument constructor that initializes the two buffers
     * @param sharedInputBuffer The input buffer for putting the generated coefficients
     * @param sharedOutputBuffer The output buffer for taking the solutions back
     */
    public Master(BlockingBuffer sharedInputBuffer, BlockingBuffer sharedOutputBuffer) {
        this.sharedInputBuffer = sharedInputBuffer;
        this.sharedOutputBuffer = sharedOutputBuffer;
    }

    /**
     * Runs in a separate thread. Generates three random integers between -1000 and 1000 and puts them in the buffer
     * the specified amount of times. Reads back from the output buffer when it is done generating the numbers
     */
    @Override
    public void run() {
        try {
            // Generate the coefficient arrays and put them on the buffer
            for (int i = 0; i < sharedOutputBuffer.getSize(); ++i) {
                Root[] rootArray = new Root[]{
                        new Root(generator.nextInt(2000) - 1000, 0),
                        new Root(generator.nextInt(2000) - 1000, 0),
                        new Root(generator.nextInt(2000) - 1000, 0)};
                sharedInputBuffer.blockingPut(rootArray);
            }

            // Placing an empty array on the buffer to signal to slaves that it is done
            sharedInputBuffer.blockingPut(new Root[]{});

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // If the user chose the first option, get the solutions from the output buffer and print the roots
        if (sharedOutputBuffer.getChoice() == 1) {
            try {
                for (int i = 0; i < sharedOutputBuffer.getSize(); ++i) {
                    Root[] roots = sharedOutputBuffer.blockingGet();
                    System.out.printf("Root 1: %-30sRoot 2: %s%n", roots[0], roots[1]);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}