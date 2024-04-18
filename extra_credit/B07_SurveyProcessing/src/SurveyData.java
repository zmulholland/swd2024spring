import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Scanner;

public class SurveyData {

    private HashMap<String, Integer> data;
    public SurveyData() {
        data = new HashMap<String, Integer>();
    }

    public void loadData(String file) throws IOException {
        Scanner scanner = new Scanner(Paths.get(file));
        scanner.useDelimiter(",|\n");

        String gender = scanner.next();
        String age = scanner.next();
        String state = scanner.next();
        String product = scanner.next();
        String rating = scanner.next();

        while (scanner.hasNext()) {
            gender = scanner.next();
            age = scanner.next();
            state = scanner.next();
            product = scanner.next();
            rating = scanner.next();

            if (data.containsKey(rating + product + gender)) {
                data.put(rating + product + gender, data.get(rating + product + gender) + 1);
            } else {
                data.put(rating + product + gender, 1);
            }

            if (data.containsKey(rating + product + age)) {
                data.put(rating + product + age, data.get(rating + product + age) + 1);
            } else {
                data.put(rating + product + age, 1);
            }

            if (data.containsKey(rating + product + state)) {
                data.put(rating + product + state, data.get(rating + product + state) + 1);
            } else {
                data.put(rating + product + state, 1);
            }
        }
    }

    public void writeData(String file, String product, String demographic) throws FileNotFoundException {
        Formatter output = new Formatter(file);
        output.format("Rating,Frequency");

        for (int i = 0; i < 6; ++i) {
            if (data.containsKey(i + product + demographic)) {
                output.format("%d,%d%n", i, data.get(i + product + demographic));
                System.out.printf("%d,%d%n", i, data.get(i + product + demographic));
            } else {
                output.format("%d,0%n", i);
                System.out.printf("%d,0%n", i);
            }
        }
    }
}
