/**
 *
 *
 * @author Zack Mulholland
 */

import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class Slave implements Runnable {
    private final BlockingBuffer sharedInputBuffer;
    private final BlockingBuffer sharedOutputBuffer;
    public Slave(BlockingBuffer sharedInputBuffer, BlockingBuffer sharedOutputBuffer) {
        this.sharedInputBuffer = sharedInputBuffer;
        this.sharedOutputBuffer = sharedOutputBuffer;
    }

    @Override
    public void run() {
            Root[] coefficients;
            try {
                coefficients = sharedInputBuffer.blockingGet();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Root[] roots = new Root[2];
            solve(roots,
                    coefficients[0].getMagnitude(), coefficients[1].getMagnitude(), coefficients[2].getMagnitude());

            try {
                sharedOutputBuffer.blockingPut(roots);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
    }

    public void solve(Root[] roots, double a, double b, double c) {
        double determinant = b * b - 4 * a * c;
        if (determinant > 0.0001) {
            roots[0] = new Root(((-1) * b + Math.pow(determinant, 0.5)) / (2.0 * a), false);
            roots[1] = new Root(((-1) * b - Math.pow(determinant, 0.5)) / (2.0 * a), false);
        } else if (determinant > -0.0001 && determinant <= 0.0001) {
            roots[0] = new Root(((-1) * b) / (2.0 * a), false);
            roots[1] = roots[2];
        } else {
            roots[0] = new Root(((-1) * b + Math.pow((-1 * determinant), 0.5)) / (2.0 * a), true);
            roots[1] = new Root(((-1) * b - Math.pow((-1 * determinant), 0.5)) / (2.0 * a), true);
        }
    }
}
