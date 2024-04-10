// Fig. 21.12: StackComposition.java
// StackComposition uses a composed List object.
/**
 * Copied from the textbook. Uses List class to implement a stack.
 */
package datastructures;

public class StackComposition<T> {
    /**
     * The list that the stack uses
     */
    private List<T> stackList;

    // constructor

    /**
     * No-argument constructor that creates the stack.
     */
    public StackComposition() {
        stackList = new List<T>("stack");
    }

    // add object to stack

    /**
     * Inserts data at the front of the list.
     * @param object
     */
    public void push(T object) {
        stackList.insertAtFront(object);
    }

    // remove object from stack

    /**
     * Removes and returns data from the front of the list
     * @return The data being removed
     * @throws EmptyListException If the list is empty
     */
    public T pop() throws EmptyListException {
        return stackList.removeFromFront();
    }

    // determine if stack is empty

    /**
     * Determines if the stack is empty
     * @return true if empty, false if not empty
     */
    public boolean isEmpty() {
        return stackList.isEmpty();
    }

    // output stack contents

    /**
     * Prints the contents of the stack using the List.print() method.
     */
    public void print() {
        stackList.print();
    }
} // end class StackComposition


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
