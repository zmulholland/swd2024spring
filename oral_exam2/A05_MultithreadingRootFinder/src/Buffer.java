/**
 * Copied from textbook example 23.16
 *
 * @author Zack Mulholland
 */

public interface Buffer  {
    // place int value into Buffer
    public void blockingPut(Root[] value) throws InterruptedException;

    // return int value from Buffer
    public Root[] blockingGet() throws InterruptedException;
}

