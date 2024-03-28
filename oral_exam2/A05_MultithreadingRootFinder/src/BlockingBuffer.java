/**
 * Holds an ArrayBlockingQueue (the blocking/circular buffer), contains a three-argument constructor, and four public
 * methods
 *
 * @author Zack Mulholland
 */

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingBuffer implements Buffer {
    /**
     * The circular/blocking buffer. Holds arrays of Root.
     */
    private final ArrayBlockingQueue<Root[]> buffer; // shared buffer

    /**
     * The amount of total data that will be going through the buffer
     */
    private final int size;

    /**
     * The choice that the user chose (1=30 sets, 2=3000 sets)
     */
    private final int choice;

    /**
     * Three-argument constructor which initializes the buffer, size, and choice
     * @param capacity The capacity of the buffer
     * @param size The amount of data that will be going through the buffer
     * @param choice The user's choice of action
     */
    public BlockingBuffer(int capacity, int size, int choice) {
        buffer = new ArrayBlockingQueue<Root[]>(capacity);
        this.size = size;
        this.choice = choice;
    }

    /**
     * Places the root into the buffer
     * @param root The array of roots to be placed in the buffer
     * @throws InterruptedException
     */
    @Override
    public void blockingPut(Root[] root) throws InterruptedException {
        buffer.put(root); // place root in buffer
    }

    /**
     * Returns an array of roots from the buffer
     * @return An array of roots
     * @throws InterruptedException
     */
    @Override
    public Root[] blockingGet() throws InterruptedException {
        Root[] roots = buffer.take(); // remove roots from buffer

        return roots;
    }

    /**
     * Getter for size
     * @return The amount remaining
     */
    public int getSize() {
        return size;
    }

    /**
     * Getter for choice
     * @return The user's choice
     */
    public int getChoice() {
        return choice;
    }
}
