/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class AnimalZooDriver {

    /**
     * XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Animal> zoo = new ArrayList<Animal>();
        // Adding four animals to the zoo
        zoo.add(new Lion("Larry", 12, 30, 2005));
        zoo.add(new Zebra("Hareld", 3, 14, 2016));
        zoo.add(new Bird("Todd", 5, 1, 1999));
        zoo.add(new Snake("Coleman", 12, 10, 2001));

        System.out.println("Current animals: ");
        for (Animal animal : zoo) {
            System.out.println(animal);
        }

        int userSelection = 0; // What the user selects for its option
        // Loop to give the zookeeper options
        while (userSelection != 4) {
            try {
                // Present the user with options
                System.out.print(String.format("Choose your option:%n1. Add a new animal to the zoo%n" +
                        "2. Feed the animals%n3. Display all animals in the zoo%n4. Quit program%nYour selection: "));
                userSelection = scanner.nextInt();
                while(userSelection < 1 || userSelection > 4) { // Make sure user selects one of the options
                    System.out.print(String.format("Please enter a valid number.%nYour selection: "));
                    userSelection = scanner.nextInt();
                }

                // Carry out options
                if (userSelection == 1) {
                    int animalChoice = 0;
                    System.out.println("Which animal would you like to add?%n1-Lion 2-Zebra 3-Snake 4-Bird%n");
                    System.out.print("Your selection: ");
                    animalChoice = scanner.nextInt();
                    while(animalChoice < 1 || animalChoice > 4) { // Make sure user selects one of the options
                        System.out.print(String.format("Please enter a valid number.%nYour selection: "));
                        animalChoice = scanner.nextInt();
                    }

                    // Get all info
                    System.out.print("Name of animal: ");
                    String name = scanner.next();
                    System.out.print("Birth year: ");
                    int year = scanner.nextInt();
                    System.out.print("Birth month (as a number): ");
                    int month = scanner.nextInt();
                    System.out.print("Birth day (of the month): ");
                    int day = scanner.nextInt();

                    // Add the correct animal to the zoo
                    if (animalChoice == 1) {
                        zoo.add(new Lion(name, month, day, year));
                    } else if (animalChoice == 2) {
                        zoo.add(new Zebra(name, month, day, year));
                    } else if (animalChoice == 3) {
                        zoo.add(new Snake(name, month, day, year));
                    } else if (animalChoice == 4) {
                        zoo.add(new Bird(name, month, day, year));
                    }


                } else if (userSelection == 2) {    // Feed the animals
                    for (Animal animal : zoo) {
                        System.out.println(animal.feed());
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("Wrong input type, please try again.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
