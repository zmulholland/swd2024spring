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
        int choice;     // The option the user picks
        int size = 0;       // The amount of sets to be generated
        Scanner scanner = new Scanner(System.in);   // Scanner for reading the user's input
        System.out.print("Enter your choice (1= generate and solve 30 sets of coefficients, " +
                "2= generate and solve 3000 sets of coefficients): ");
        choice = scanner.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.print("Please enter 1 or 2: ");
            choice = scanner.nextInt();
        }

        // Assigning size based on the choice
        if (choice == 1) {
            size = 30;
        } else if (choice == 2) {
            size = 3000;
        }

        // Creating the two shared buffers
        BlockingBuffer sharedInputBuffer = new BlockingBuffer(10, size, choice);
        BlockingBuffer sharedOutputBuffer = new BlockingBuffer(size, size, choice);

        // Instantiating and executing all 10 slaves and master
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 1));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 2));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 3));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 4));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 5));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 6));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 7));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 8));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 9));
        executorService.execute(new Slave(sharedInputBuffer, sharedOutputBuffer, 10));

        executorService.execute(new Master(sharedInputBuffer, sharedOutputBuffer));

        // Shutting down the ExecutorService
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);
    }

}
