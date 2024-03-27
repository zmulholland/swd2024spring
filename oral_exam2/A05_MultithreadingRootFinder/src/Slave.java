/**
 *
 *
 * @author Zack Mulholland
 */

import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class Slave implements Runnable {
    private final ArrayBlockingQueue<List<Integer>> sharedInputBuffer;
    public Slave(ArrayBlockingQueue<List<Integer>> sharedInputBuffer) {
        this.sharedInputBuffer = sharedInputBuffer;
    }

    @Override
    public void run() {

    }

    public void solve(int a, int b, int c) {
        double root1;
        double root2;
        int determinant = b * b - 4 * a * c;
        if (determinant > 0) {
            root1 = ((-1) * b + Math.pow(determinant, 0.5)) / (2.0 * a);
            root2 = ((-1) * b - Math.pow(determinant, 0.5)) / (2.0 * a);
        } else if (determinant == 0) {
            root1 = ((-1) * b) / (2.0 * a);
            root2 = root1;
        } else {
            root1 = ((-1) * b + Math.pow((-1 * determinant), 0.5)) / (2.0 * a);
            root2 = ((-1) * b - Math.pow((-1 * determinant), 0.5)) / (2.0 * a);
        }
    }
}
