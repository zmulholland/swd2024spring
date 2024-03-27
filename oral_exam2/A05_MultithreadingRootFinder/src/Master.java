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

    public Master(BlockingBuffer sharedInputBuffer) {
        this.sharedInputBuffer = sharedInputBuffer;
    }

    @Override
    public void run() {
        try {
            sharedInputBuffer.blockingPut(new Integer[]{generator.nextInt(2000) - 1000,
                    generator.nextInt(2000) - 1000, generator.nextInt(2000) - 1000});
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}