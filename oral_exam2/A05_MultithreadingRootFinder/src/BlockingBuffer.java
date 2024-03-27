/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingBuffer implements Buffer {
    private final ArrayBlockingQueue<Root[]> buffer; // shared buffer

    public BlockingBuffer() {
        buffer = new ArrayBlockingQueue<Root[]>(10);
    }

    // place value into buffer
    @Override
    public void blockingPut(Root[] value) throws InterruptedException {
        buffer.put(value); // place value in buffer
    }

    // return value from buffer
    @Override
    public Root[] blockingGet() throws InterruptedException {
        Root[] readValue = buffer.take(); // remove value from buffer

        return readValue;
    }
}
