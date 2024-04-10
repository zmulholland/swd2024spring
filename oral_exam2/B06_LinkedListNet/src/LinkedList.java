/**
 * Implements a linked list using class Node. Contains a default constructor and four public methods
 *
 * @author Zack Mulholland
 */

public class LinkedList {
    /**
     * Start node of the list
     */
    private Node startNode;

    /**
     * Current node of the list - used for indexing and inserting/removing
     */
    private Node currentNode;

    /**
     * Previous node used for inserting/removing
     */
    private Node previousNode;

    /**
     * The size of the linked list
     */
    private int size;

    /**
     * Default constructor which sets the necessary data to null and 0
     */
    public LinkedList() {
        startNode = null;
        currentNode = null;
        previousNode = null;
        size = 0;
    }

    /**
     * Inserts the node at the front of the list- calls insert with an index at 0
     * @param node
     */
    public void insertAtFront(Node node) {
        insert(node, 0);
    }

    /**
     * Inserts a node at a specific index
     * @param node The node to be inserted
     * @param index The index it should be inserted at
     */
    public void insert(Node node, int index) {
        if (size == 0) {
            if (index != 0) {
                throw new NullPointerException();    // Throw an error
            } else {
                startNode = node;
            }
        } else if (index == 0) {
            node.setNext(startNode);
            startNode = node;
        } else {
            try {
                currentNode = startNode;
                for (int i = 0; i < index; ++i) {   // Iterate until the correct index is found
                    previousNode = currentNode;
                    currentNode = currentNode.getNext();
                }
            } catch (Exception e) {
                // In case the index is out of bounds
                throw e;
            }

            // Insert the node at the currentNode position
            previousNode.setNext(node);
            node.setNext(currentNode);
        }

        size++; // Increment the size by one
    }

    /**
     * Returns a string containing the contents of the linked list starting at the first node
     * @return The data of the nodes in the list
     */
    public String getList() {
        currentNode = startNode;
        // Creating a StringBuilder
        StringBuilder buffer = new StringBuilder("");
        buffer.ensureCapacity(200);
        int i = 0;
        while (currentNode != null) {
            // Append the data
            buffer.append(i);
            buffer.append(": ");
            buffer.append(currentNode.getData());
            buffer.append("\n");
            currentNode = currentNode.getNext();
            ++i;
        }

        return buffer.toString();
    }

    /**
     * Deletes a node from an index
     * @param index The index of the node to be deleted
     */
    public void delete(int index) {
        try {
            currentNode = startNode;
            if (index == 0) {   // If deleting the startNode, update startNode
                startNode = startNode.getNext();
            } else {        // Find the index
                for (int i = 0; i < index; ++i) {
                    previousNode = currentNode;
                    currentNode = currentNode.getNext();
                }
                // Remove the node from the chain
                previousNode.setNext(currentNode.getNext());

            }
        } catch (Exception e) {
            throw e;    // In case the index is invalid
        }
    }


}