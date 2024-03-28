/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingBuffer implements Buffer {
    private final ArrayBlockingQueue<Root[]> buffer; // shared buffer

    private final int size;

    private final int choice;

    public BlockingBuffer(int capacity, int size, int choice) {
        buffer = new ArrayBlockingQueue<Root[]>(capacity);
        this.size = size;
        this.choice = choice;
    }

    // place value into buffer
    @Override
    public void blockingPut(Root[] value) throws InterruptedException {
        buffer.put(value); // place value in buffer
    }

    // return value from buffer
    @Override
    public Root[] blockingGet() throws InterruptedException {
        Root[] roots = buffer.take(); // remove value from buffer

        return roots;
    }

    /**
     * Getter for size
     * @return The amount remaining
     */
    public int getSize() {
        return size;
    }

    public int getChoice() {
        return choice;
    }
}
