/**
 * Interface that contains two public method signatures
 *
 * @author Zack Mulholland
 */

public interface Buffer  {
    /**
     * Signature for putting an array of Roots on the buffer
     * @param value A Root array
     * @throws InterruptedException
     */
    public void blockingPut(Root[] value) throws InterruptedException;

    /**
     * Signature for taking an array of Roots from the buffer
     * @return A Root array
     * @throws InterruptedException
     */
    public Root[] blockingGet() throws InterruptedException;
}

