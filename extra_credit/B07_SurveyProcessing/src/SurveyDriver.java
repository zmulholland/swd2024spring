/**
 * Driver for the SurveyData class
 *
 * @author Zack Mulholland
 */

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
public class SurveyDriver {

    /**
     * Gathers the input file, product to sort on, demographic to sort on, and output file from the user.
     * @param args
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Please provide the input file of source data: ");
        SurveyData survey = new SurveyData();
        String inputFile = scanner.next();

        String product;
        String demographic;
        String outputFile;
        System.out.print("Please enter the product to filter on: " );
        scanner.nextLine();
        product = scanner.nextLine();
        System.out.print("Please enter a demographic attribute to filter on. " +
                "Enter a value contained in any of the following columns [Gender|Age Group|State of Residence]: ");
        demographic = scanner.next();
        System.out.print("Provide the output csv location: ");
        outputFile = scanner.next();

        try {
            survey.loadData(inputFile, product, demographic);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            survey.writeData(outputFile);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
