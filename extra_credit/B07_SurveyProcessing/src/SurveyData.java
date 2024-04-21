/**
 * Contains a no-argument constructor and two public methods.
 *
 * @author Zack Mulholland
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SurveyData {

    /**
     * The HashMap used for sorting the ratings
     */
    private HashMap<Character, Integer> data;

    /**
     * No-argument constructor that initializes the HashMap
     */
    public SurveyData() {
        data = new HashMap<Character, Integer>();
    }

    /**
     * Opens the file, and when the user's demographic and product is found,
     * it puts the rating into the HashMap and updates the frequency
     * @param file The input file
     * @param userProduct The product the user wants to filter by
     * @param demographic The demographic the user wants to filter by
     * @throws IOException
     */
    public void loadData(String file, String userProduct, String demographic) throws IOException {
        Scanner scanner = new Scanner(Paths.get(file));
        scanner.useDelimiter(",|\n");

        String gender = scanner.next();
        String age = scanner.next();
        String state = scanner.next();
        String product = scanner.next();
        String rating = scanner.next();

        for (int i = 0; i < 1000; ++i) {
            gender = scanner.next();
            age = scanner.next();
            state = scanner.next();
            product = scanner.next();
            rating = scanner.next();

            if (userProduct.equals(product)) {
                if (demographic.equals(gender) || demographic.equals(age) || demographic.equals(state)) {
                    if (data.containsKey(rating.charAt(0))) {
                        data.put(rating.charAt(0), data.get(rating.charAt(0)) + 1);
                    } else {
                        data.put(rating.charAt(0), 1);
                    }
                }
            }
        }
    }

    /**
     * Writes the contents of the HashMap to the output file.
     * @param file The output file
     * @throws FileNotFoundException
     */
    public void writeData(String file) throws FileNotFoundException {
        Formatter output = new Formatter(file);
        output.format("Rating,Frequency%n");

        for (Integer i = 1; i < 6; ++i) {
            if (data.containsKey(i.toString().charAt(0))) {
                output.format("%d,%d%n", i, data.get(i.toString().charAt(0)));
            } else {
                output.format("%d,0%n", i);
            }
        }

        output.close();
    }
}
