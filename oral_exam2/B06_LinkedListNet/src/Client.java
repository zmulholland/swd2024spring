/**
 *
 *
 * @author Zack Mulholland
 */

import javax.swing.*;
import java.awt.*;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Client extends JFrame {
    /**
     * JComboBox for the user's option
     */
    private JComboBox userOption;

    /**
     * Label for the data
     */
    private JLabel dataLabel;

    /**
     * Label for the index
     */
    private JLabel indexLabel;

    /**
     * A blank label
     */
    private JLabel blankLabel;

    /**
     * JTextField for the user to enter the data
     */
    private JTextField insertElementData;

    /**
     * JTextField for the user to enter the index
     */
    private JTextField elementIndex;

    /**
     * Button for the user to confirm the insertion/deletion
     */
    private JButton enterButton;

    /**
     * Button for user to print the list
     */
    private JButton printListButton;

    /**
     * Button for user to end the connection
     */
    private JButton closeConnectionButton;

    /**
     * Text area that displays messages to the user
     */
    private JTextArea messagePrint;

    private ObjectOutputStream output; // output stream to server
    private ObjectInputStream input; // input stream from server
    private String message = ""; // message from server
    private String chatServer; // host server for this application
    private Socket client; // socket to communicate with server


    public Client(String host) {
        super("Client");    // Name for the window

        chatServer = host;

        // Setting all the formatting and Swing components
        setLayout(new GridLayout(1, 1));
        Box oneBox = Box.createVerticalBox();   // One big vertical box for the whole thing
        // Different nested boxes
        Box topBox = Box.createHorizontalBox();
        Box topLeftBox = Box.createVerticalBox();
        Box topMiddleBox = Box.createVerticalBox();
        Box topRightBox = Box.createVerticalBox();
        topBox.add(topLeftBox);
        topBox.add(topMiddleBox);
        topBox.add(topRightBox);

        // The ComboBox whether to insert or delete
        userOption = new JComboBox(new String[]{"Insert an element", "Delete an element"});
        topLeftBox.add(userOption);

        dataLabel = new JLabel("Data: ");
        insertElementData = new JTextField();
        topMiddleBox.add(dataLabel);
        topMiddleBox.add(insertElementData);

        indexLabel = new JLabel("Index: ");
        elementIndex = new JTextField();
        topRightBox.add(indexLabel);
        topRightBox.add(elementIndex);

        enterButton = new JButton("Enter");
        topBox.setMaximumSize(new Dimension(800, 2));
        topBox.add(enterButton);

        oneBox.add(topBox);

        Box middleBox = Box.createHorizontalBox();
        printListButton = new JButton("Print List");
        closeConnectionButton = new JButton("Close Connection");
        middleBox.add(printListButton);
        middleBox.add(closeConnectionButton);

        oneBox.add(middleBox);

        messagePrint = new JTextArea();
        messagePrint.setEditable(false);
        messagePrint.setPreferredSize(new Dimension(800, 10));
        oneBox.add(messagePrint);

        add(oneBox);
    }

}
