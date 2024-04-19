import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SurveyData {

    private HashMap<Character, Integer> data;
    public SurveyData() {
        data = new HashMap<Character, Integer>();
    }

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
            System.out.println(product);
            rating = scanner.next();
            System.out.println(rating);

            if (userProduct.equals(product)) {
                System.out.println("rating equals " + rating);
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

    public void writeData(String file) throws FileNotFoundException {
        Formatter output = new Formatter(file);
        output.format("Rating,Frequency");

        for (Integer i = 0; i < 6; ++i) {
            if (data.containsKey(i.toString().charAt(0))) {
                output.format("%d,%d%n", i, data.get(i.toString().charAt(0)));
            } else {
                output.format("%d,0%n", i);
            }
        }
    }
}
