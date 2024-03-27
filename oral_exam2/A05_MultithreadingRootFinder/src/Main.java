import java.security.SecureRandom;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *
 *
 * @author Zack Mulholland
 */
public class Main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newCachedThreadPool();
        BlockingBuffer sharedInputBuffer = new BlockingBuffer();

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

        executorService.execute(new Master(sharedInputBuffer));
    }

}
