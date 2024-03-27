/**
 * Copied from textbook example 23.16
 *
 * @author Zack Mulholland
 */

public interface Buffer {
    // place int value into Buffer
    public void blockingPut(Integer[] value) throws InterruptedException;

    // return int value from Buffer
    public Integer[] blockingGet() throws InterruptedException;
}

