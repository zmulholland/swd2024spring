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
    private int amountSolved;
    private final int slaveNumber;
    public Slave(BlockingBuffer sharedInputBuffer, BlockingBuffer sharedOutputBuffer, int slaveNumber) {
        this.sharedInputBuffer = sharedInputBuffer;
        this.sharedOutputBuffer = sharedOutputBuffer;
        this.amountSolved = 0;
        this.slaveNumber = slaveNumber;
    }

    @Override
    public void run() {
        for (int i = 0; i < sharedOutputBuffer.getSize() / 10; ++i) {
            Root[] coefficients;
            try {
                coefficients = sharedInputBuffer.blockingGet();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Root[] roots = new Root[2];
            solve(roots,
                    coefficients[0].getReal(), coefficients[1].getReal(), coefficients[2].getReal());

            try {
                sharedOutputBuffer.blockingPut(roots);
                amountSolved++;

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        if (sharedOutputBuffer.getChoice() == 2) {
            System.out.printf("Sets solved by slave #%d: %d%n",slaveNumber, amountSolved);
        }
    }

    public void solve(Root[] roots, double a, double b, double c) {
        double determinant = b * b - 4 * a * c;
        if (determinant > 0.0001) {
            roots[0] = new Root(((-1) * b + Math.pow(determinant, 0.5)) / (2.0 * a), 0);
            roots[1] = new Root(((-1) * b - Math.pow(determinant, 0.5)) / (2.0 * a), 0);
        } else if (determinant > -0.0001 && determinant <= 0.0001) {
            roots[0] = new Root(((-1) * b) / (2.0 * a), 0);
            roots[1] = roots[2];
        } else {
            roots[0] = new Root(((-1) * b) / (2.0 * a),
                    Math.pow((-1 * determinant), 0.5) / (2.0 * a));
            roots[1] = new Root(((-1) * b) / (2.0 * a),
                    (-1) * Math.pow((-1 * determinant), 0.5) / (2.0 * a));
        }
    }
}
