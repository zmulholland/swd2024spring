/**
 *
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newCachedThreadPool();
        int choice;
        System.out.println("Enter your choice: ");
        Scanner scanner = new Scanner(System.in);
        choice = scanner.nextInt();
        int size;
        if (choice == 1) {
            size = 30;
        } else {
            size = 3000;
        }
        BlockingBuffer sharedInputBuffer = new BlockingBuffer(10, size);
        BlockingBuffer sharedOutputBuffer = new BlockingBuffer(size, size);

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
