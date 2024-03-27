/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingBuffer implements Buffer {
    private final ArrayBlockingQueue<Root[]> buffer; // shared buffer

    /**
     * Boolean that lets the shared classes know when it is done
     */
    private boolean done = false;

    private int size;

    public BlockingBuffer(int capacity, int size) {
        buffer = new ArrayBlockingQueue<Root[]>(capacity);
        this.size = size;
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
        size--;

        return roots;
    }

    /**
     * Setter for done
     * @param done The value to be updated
     */
    public void setDone(boolean done) {
        this.done = done;
    }

    /**
     * Getter for done
     * @return Whether the program is done
     */
    public boolean isDone() {
        return done;
    }

    /**
     * Getter for size
     * @return The amount remaining
     */
    public int getSize() {
        return size;
    }
}
