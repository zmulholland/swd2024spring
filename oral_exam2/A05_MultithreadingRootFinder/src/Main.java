/**
 *
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.security.SecureRandom;

public class Main {
    /**
     * The executor service for running the threads
     */
    ExecutorService executorService;

    /**
     * Random number generator for the polynomials
     */
    private static final SecureRandom generator = new SecureRandom();

    private final ArrayBlockingQueue<List<Integer>> sharedInputBuffer;

    public Main() {
        executorService = Executors.newCachedThreadPool();
        sharedInputBuffer = new ArrayBlockingQueue<List<Integer>>(10);


        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));
        executorService.execute(new Slave(sharedInputBuffer));


    }
}