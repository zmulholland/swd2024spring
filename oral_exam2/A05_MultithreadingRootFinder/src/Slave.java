/**
 * Contains a three-argument constructor and two public methods
 *
 * @author Zack Mulholland
 */

public class Slave implements Runnable {
    /**
     * The input buffer for taking the generated coefficients from master
     */
    private final BlockingBuffer sharedInputBuffer;

    /**
     * The output buffer for placing the solutions
     */
    private final BlockingBuffer sharedOutputBuffer;

    /**
     * Keeping track of the amount of sets this particular slave has solved
     */
    private int amountSolved;

    /**
     * The identifying number for the slave
     */
    private final int slaveNumber;

    /**
     * Three-argument constructor which initializes the buffers, amountSolved, and slaveNumber
     * @param sharedInputBuffer The input buffer which is used to take the sets from the master class
     * @param sharedOutputBuffer The output buffer which is used to place the solutions to the sets
     * @param slaveNumber The identifying number for the slave
     */
    public Slave(BlockingBuffer sharedInputBuffer, BlockingBuffer sharedOutputBuffer, int slaveNumber) {
        this.sharedInputBuffer = sharedInputBuffer;
        this.sharedOutputBuffer = sharedOutputBuffer;
        this.amountSolved = 0; // This slave has currently solved 0 sets
        this.slaveNumber = slaveNumber;
    }

    /**
     * Takes its portion of sets from the input buffer, solves them, and places the solutions on the output buffer
     */
    @Override
    public void run() {
        // Run for its share of times
        while (true) {
            Root[] coefficients;    // Array that holds the coefficients from the buffer
            try {
                coefficients = sharedInputBuffer.blockingGet();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            // As long as there are still sets to solve, solve it
            if (coefficients.length != 0) {
                Root[] roots = new Root[2];
                // Call solve method
                solve(roots,
                        coefficients[0].getReal(), coefficients[1].getReal(), coefficients[2].getReal());

                // Place the solutions on the output buffer and increment amountSolved
                try {
                    sharedOutputBuffer.blockingPut(roots);
                    amountSolved++;

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                // If the sets are done solving,
                // put the empty array back on the buffer to make sure the other slaves get it
                try {
                    sharedInputBuffer.blockingPut(coefficients);
                    // Break out of the loop
                    break;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        // Print out the amount solved by this slave, if the user selected option 2
        if (sharedOutputBuffer.getChoice() == 2) {
            System.out.printf("Sets solved by slave #%d: %d%n", slaveNumber, amountSolved);
        }
    }

    /**
     * Produces the solutions to the three coefficients given
     * @param roots The array that the solutions go to
     * @param a The first coefficient
     * @param b The second coefficient
     * @param c The third coefficient
     */
    public void solve(Root[] roots, double a, double b, double c) {
        // Using the quadratic formula to find the determinant
        double determinant = b * b - 4 * a * c;
        // If the determinant is positive, find the results and set imaginary to zero
        if (determinant > 0.0001) {
            roots[0] = new Root(((-1) * b + Math.pow(determinant, 0.5)) / (2.0 * a), 0);
            roots[1] = new Root(((-1) * b - Math.pow(determinant, 0.5)) / (2.0 * a), 0);
        } else if (determinant > -0.0001) {
            // If the determinant is close enough to zero, the roots should be the same and the imaginary part is zero
            roots[0] = new Root(((-1) * b) / (2.0 * a), 0);
            roots[1] = roots[2];
        } else {
            // If the determinant is negative, Set the real and imaginary parts
            roots[0] = new Root(((-1) * b) / (2.0 * a),
                    Math.pow((-1 * determinant), 0.5) / (2.0 * a));
            roots[1] = new Root(((-1) * b) / (2.0 * a),
                    (-1) * Math.pow((-1 * determinant), 0.5) / (2.0 * a));
        }
    }
}
