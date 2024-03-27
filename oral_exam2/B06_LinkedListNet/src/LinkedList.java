/**
 *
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

    public void insert(Node node, int index) {
        if (size == 0 ) {
            startNode = node;
        } else if (index == 0) {
            node.setNext(startNode);
            startNode = node;
        } else {
            try {
                currentNode = startNode;
                for (int i = 0; i < index; ++i) {
                    previousNode = currentNode;
                    currentNode = currentNode.getNext();
                }
            } catch (Exception e) {
                throw e;
            }

            previousNode.setNext(node);
            node.setNext(currentNode);
        }

        size++;
    }

    public void printList() {
        currentNode = startNode;
        while (currentNode != null) {
            System.out.println(currentNode.getData());
            currentNode = currentNode.getNext();
        }
    }


}