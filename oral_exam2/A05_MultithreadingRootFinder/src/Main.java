/**
 * Main program that creates an ExecutorService object and runs the master and 10 slaves. Prompts the user to select
 * which option and initializes the variables according to that option.
 *
 * @author Zack Mulholland
 */

import java.security.SecureRandom;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    /**
     * Main method which prompts the user to pick a choice and creates the threads
     * @param args
     * @throws InterruptedException
     */
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newCachedThreadPool();
        int choice;     // The option the user picks
        int size = 0;       // The amount of sets to be generated
        Scanner scanner = new Scanner(System.in);   // Scanner for reading the user's input
        System.out.print("Enter your choice (1= generate and solve 30 sets of coefficients, " +
                "2= generate and solve 3000 sets of coefficients): ");
        choice = scanner.nextInt();

        // Make sure the user enters 1 or 2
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

        // Instantiating and executing all 10 slaves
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
        // Instantiating the master
        executorService.execute(new Master(sharedInputBuffer, sharedOutputBuffer));

        // Shutting down the ExecutorService
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);
    }

}
