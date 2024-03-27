/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingBuffer implements Buffer {
    private final ArrayBlockingQueue<Integer[]> buffer; // shared buffer

    public BlockingBuffer() {
        buffer = new ArrayBlockingQueue<Integer[]>(10);
    }

    // place value into buffer
    @Override
    public void blockingPut(Integer[] value) throws InterruptedException {
        buffer.put(value); // place value in buffer
        System.out.printf("%s%2d\t%s%d%n", "Producer writes ", value,
                "Buffer cells occupied: ", buffer.size());
    }

    // return value from buffer
    @Override
    public Integer[] blockingGet() throws InterruptedException {
        Integer[] readValue = buffer.take(); // remove value from buffer
        System.out.printf("%s %2d\t%s%d%n", "Consumer reads ",
                readValue, "Buffer cells occupied: ", buffer.size());

        return readValue;
    }
}
