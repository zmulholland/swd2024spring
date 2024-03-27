/**
 *
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newCachedThreadPool();
        BlockingBuffer sharedInputBuffer = new BlockingBuffer(10, 30);
        BlockingBuffer sharedOutputBuffer = new BlockingBuffer(30, 30);

        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer));

        executorService.execute(new Master(sharedInputBuffer, sharedOutputBuffer));

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);
    }

}
