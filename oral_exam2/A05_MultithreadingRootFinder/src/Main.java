/**
 *
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class Main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newCachedThreadPool();
        BlockingBuffer sharedInputBuffer = new BlockingBuffer();
        BlockingBuffer sharedOutputBuffer = new BlockingBuffer();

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
    }

}
