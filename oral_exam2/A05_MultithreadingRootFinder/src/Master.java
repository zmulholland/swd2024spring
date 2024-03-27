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

    private final BlockingBuffer sharedOutputBuffer;

    public Master(BlockingBuffer sharedInputBuffer, BlockingBuffer sharedOutputBuffer) {
        this.sharedInputBuffer = sharedInputBuffer;
        this.sharedOutputBuffer = sharedOutputBuffer;
    }

    @Override
    public void run() {
        try {
            sharedInputBuffer.blockingPut(
                    new Root[]{new Root(generator.nextInt(2000) - 1000, false),
                    new Root(generator.nextInt(2000) - 1000, false),
                            new Root((generator.nextInt(2000) - 1000), false)});
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}