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

        int i = 0;
        while (scanner.hasNext()) {
            gender = scanner.next();
            age = scanner.next();
            state = scanner.next();
            product = scanner.next();
            rating = scanner.next();
            //System.out.println(rating);

            if (i == 0){
                System.out.println(product + gender + rating);
            }

            if (data.containsKey(product + gender + rating)) {
                data.put(product + gender + rating, data.get(product + gender + rating) + 1);
            } else {
                data.put(product + gender + rating, 1);
            }

            if (data.containsKey(product + age + rating)) {
                data.put(product + age + rating, data.get(product + age + rating) + 1);
            } else {
                data.put(product + age + rating, 1);
            }

            if (data.containsKey(product + state + rating)) {
                data.put(product + state + rating, data.get(product + state + rating) + 1);
            } else {
                data.put(product + state + rating, 1);
            }
            ++i;
        }
    }

    public void writeData(String file, String product, String demographic) throws FileNotFoundException {
        Formatter output = new Formatter(file);
        output.format("Rating,Frequency");

        for (Integer i = 0; i < 6; ++i) {
            if (data.containsKey(product + demographic + i.toString())) {
                output.format("%d,%d%n", i, data.get(product + demographic + i.toString()));
                System.out.printf("%d,%d%n", i, data.get(product + demographic + i.toString()));
            } else {
                output.format("%d,0%n", i);
                System.out.printf("%d,0%n", i);
            }
        }
    }
}
