// Fig. 21.3: List.java
// ListNode and List class declarations.
/**
 * Copied from the textbook. ListNode and List classes. A list is consistent of multiple ListNodes.
 */
package datastructures;

// class to represent one node in a list
class ListNode<T> {
    // package access members; List can access these directly
    /**
     * The data of the node.
     */
    T data; // data for this node

    /**
     * The next node in the list
     */
    ListNode<T> nextNode; // reference to the next node in the list

    // constructor creates a ListNode that refers to object

    /**
     * One-argument constructor that creates a node with object as its data and its next node is null
     * @param object
     */
    ListNode(T object) {
        this(object, null);
    }

    // constructor creates ListNode that refers to the specified
    // object and to the next ListNode

    /**
     * Two-argument constructor that sets the data and next node of the node.
     * @param object
     * @param node
     */
    ListNode(T object, ListNode<T> node) {
        data = object;
        nextNode = node;
    }

    // return reference to data in node
    /**
     * Returns the data of the node
     * @return The data of the node
     */
    T getData() {
        return data;
    }

    // return reference to next node in list

    /**
     * Returns the next node in the list
     * @return The next node in the list
     */
    ListNode<T> getNext() {
        return nextNode;
    }
} // end class ListNode<T>

// class List definition
public class List<T> {
    /**
     * The first node of the list
     */
    private ListNode<T> firstNode;

    /**
     * The last node of the list
     */
    private ListNode<T> lastNode;

    /**
     * The name of the list
     */
    private String name; // string like "list" used in printing

    // constructor creates empty List with "list" as the name

    /**
     * No-argument constructor that initializes the list to be named "list".
     */
    public List() {
        this("list");
    }

    // constructor creates an empty List with a name

    /**
     * One-argument constructor that sets the name of the list and sets the first and last nodes to null.
     * @param listName
     */
    public List(String listName) {
        name = listName;
        firstNode = lastNode = null;
    }

    // insert item at front of List

    /**
     * Inserts an item at the front of the list
     * @param insertItem The item to be inserted
     */
    public void insertAtFront(T insertItem) {
        if (isEmpty()) // firstNode and lastNode refer to same object
            firstNode = lastNode = new ListNode<T>(insertItem);
        else // firstNode refers to new node
            firstNode = new ListNode<T>(insertItem, firstNode);
    }

    // insert item at end of List

    /**
     * Inserts an item at the end of the list
     * @param insertItem The item to be inserted
     */
    public void insertAtBack(T insertItem) {
        if (isEmpty()) // firstNode and lastNode refer to same object
            firstNode = lastNode = new ListNode<T>(insertItem);
        else // lastNode's nextNode refers to new node
            lastNode = lastNode.nextNode = new ListNode<T>(insertItem);
    }

    // remove first node from List

    /**
     * Removes a node from the front of the list
     * @return The data of the removed node
     * @throws EmptyListException If the list is empty
     */
    public T removeFromFront() throws EmptyListException {
        if (isEmpty()) // throw exception if List is empty
            throw new EmptyListException(name);

        T removedItem = firstNode.data; // retrieve data being removed

        // update references firstNode and lastNode
        if (firstNode == lastNode)
            firstNode = lastNode = null;
        else
            firstNode = firstNode.nextNode;

        return removedItem; // return removed node data
    } // end method removeFromFront

    // remove last node from List

    /**
     * Removes a node from the back of the list
     * @return The data of the removed node
     * @throws EmptyListException If the list is empty
     */
    public T removeFromBack() throws EmptyListException {
        if (isEmpty()) // throw exception if List is empty
            throw new EmptyListException(name);

        T removedItem = lastNode.data; // retrieve data being removed

        // update references firstNode and lastNode
        if (firstNode == lastNode)
            firstNode = lastNode = null;
        else // locate new last node
        {
            ListNode<T> current = firstNode;

            // loop while current node does not refer to lastNode
            while (current.nextNode != lastNode)
                current = current.nextNode;

            lastNode = current; // current is new lastNode
            current.nextNode = null;
        }

        return removedItem; // return removed node data
    }

    // determine whether list is empty

    /**
     * Determines whether the list is empty
     * @return true if empty, false if not empty
     */
    public boolean isEmpty() {
        return firstNode == null; // return true if list is empty
    }

    // output list contents

    /**
     * Prints the contents of the list
     */
    public void print() {
        if (isEmpty()) {
            System.out.printf("Empty %s%n", name);
            return;
        }

        System.out.printf("The %s is: ", name);
        ListNode<T> current = firstNode;

        // while not at end of list, output current node's data
        while (current != null) {
            System.out.printf("%s ", current.data);
            current = current.nextNode;
        }

        System.out.println();
    }
} // end class List<T>

/**************************************************************************
 * (C) Copyright 1992-2014 by Deitel & Associates, Inc. and               *
 * Pearson Education, Inc. All Rights Reserved.                           *
 *                                                                        *
 * DISCLAIMER: The authors and publisher of this book have used their     *
 * best efforts in preparing the book. These efforts include the          *
 * development, research, and testing of the theories and programs        *
 * to determine their effectiveness. The authors and publisher make       *
 * no warranty of any kind, expressed or implied, with regard to these    *
 * programs or to the documentation contained in these books. The authors *
 * and publisher shall not be liable in any event for incidental or       *
 * consequential damages in connection with, or arising out of, the       *
 * furnishing, performance, or use of these programs.                     *
 *************************************************************************/
