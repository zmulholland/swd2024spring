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
     * Shared utput buffer for the solutions to the polynomials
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
            for (int i = 0; i < 1; ++i) {
                Root[] rootArray = new Root[]{
                        new Root(generator.nextInt(2000) - 1000, false),
                        new Root(generator.nextInt(2000) - 1000, false),
                        new Root(generator.nextInt(2000) - 1000, false)};
                sharedInputBuffer.blockingPut(rootArray);


            }

            sharedInputBuffer.setDone(true);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            //while (sharedOutputBuffer.getSize() > 20) {
                Root[] roots = sharedOutputBuffer.blockingGet();
                System.out.println("Root 1: " + roots[0] + "\tRoot 2: " + roots[1]);
            //}
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}