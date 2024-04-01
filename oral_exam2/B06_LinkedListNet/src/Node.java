/**
 * Contains a one-argument constructor and four public methods
 *
 * @author Zack Mulholland
 */
public class Node {
    /**
     * The data the node stores
     */
    private String data;

    /**
     * The next node in the linked list
     */
    private Node next;

    /**
     * One-argument constructor which initializes the data for the node and sets its next node to be null
     * @param data
     */
    public Node(String data) {
        this.data = data;
        this.next = null;
    }

    /**
     * Getter for data
     * @return The data in the node
     */
    public String getData() {
        return data;
    }

    /**
     * Setter for data
     * @param data The data to be updated
     */
    public void setData(String data) {
        this.data = data;
    }

    /**
     * Getter for the next node
     * @return The next node in the list
     */
    public Node getNext() {
        return next;
    }

    /**
     * Setter for the next ndoe
     * @param next The next node in the list
     */
    public void setNext(Node next) {
        this.next = next;
    }
}