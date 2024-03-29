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
     * Button for the user to confirm the insertion
     */
    private JButton insertButton;

    /**
     * Button for user to confirm the deletion
     */
    private JButton deleteButton;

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
        super("Client");

        chatServer = host;

        setLayout(new GridLayout(2, 1));
        Box topBox = Box.createVerticalBox();
        topBox.setLayout(new GridLayout(4, 1));

        blankLabel = new JLabel("");
        dataLabel = new JLabel("Data: ");
        indexLabel = new JLabel("Index: ");
        Box labelBox = Box.createHorizontalBox();
        topBox.add(labelBox);
        labelBox.add(blankLabel);
        labelBox.add(dataLabel);
        labelBox.add(indexLabel);
        add(topBox);

    }

}
