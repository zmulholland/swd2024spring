/**
 *
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Master implements Runnable {
    /**
     * The executor service for running the threads
     */
    ExecutorService executorService;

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
     * @param sharedInputBuffer
     * @param sharedOutputBuffer
     */
    public Master(BlockingBuffer sharedInputBuffer, BlockingBuffer sharedOutputBuffer) {
        this.sharedInputBuffer = sharedInputBuffer;
        this.sharedOutputBuffer = sharedOutputBuffer;
    }

    /**
     * Runs in a separate thread. Generates three random integers between -1000 and 1000 and puts them in the buffer
     */
    @Override
    public void run() {
        try {
            for (int i = 0; i < sharedOutputBuffer.getSize(); ++i) {
                Root[] rootArray = new Root[]{
                        new Root(generator.nextInt(2000) - 1000, 0),
                        new Root(generator.nextInt(2000) - 1000, 0),
                        new Root(generator.nextInt(2000) - 1000, 0)};
                sharedInputBuffer.blockingPut(rootArray);
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if (sharedOutputBuffer.getChoice() == 1) {
            try {
                for (int i = 0; i < sharedOutputBuffer.getSize(); ++i) {
                    Root[] roots = sharedOutputBuffer.blockingGet();
                    System.out.printf("Root 1: %-30sRoot 2: %s%n", roots[0], roots[1]);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}