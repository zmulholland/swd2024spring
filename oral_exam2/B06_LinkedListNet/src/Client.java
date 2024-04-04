/**
 * Contains a one-argument constructor and one public method
 *
 * @author Zack Mulholland
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;

public class Client extends JFrame {
    /**
     * JComboBox for the user's option
     */
    private final JComboBox userOption;

    /**
     * Integer that holds the user's comboBox option
     */
    private int boxOption = 0;

    /**
     * Label for the data
     */
    private final JLabel dataLabel;

    /**
     * Label for the index
     */
    private final JLabel indexLabel;

    /**
     * JTextField for the user to enter the data
     */
    private final JTextField insertElementData;

    /**
     * JTextField for the user to enter the index
     */
    private final JTextField elementIndex;

    /**
     * Button for the user to confirm the insertion/deletion
     */
    private final JButton enterButton;

    /**
     * Button for user to print the list
     */
    private final JButton printListButton;

    /**
     * Button for user to end the connection
     */
    private final JButton closeConnectionButton;

    /**
     * Text area that displays messages to the user
     */
    private final JTextArea messagePrint;

    /**
     * The scroll pane for the text area
     */
    private final JScrollPane scrollPane;

    /**
     * The output stream to the server
     */
    private ObjectOutputStream output;

    /**
     * The input stream from the server
     */
    private ObjectInputStream input;

    /**
     * The message that comes in from the server
     */
    private String message = "";

    /**
     * The host server for this application
     */
    private String chatServer;

    /**
     * Socket to communicate with the server
     */
    private Socket client;

    /**
     * Variable that determines when the connection will end
     */
    private boolean endConnection = false;

    /**
     * One-argument constructor which initializes the Swing GUI for the client
     * @param host The host server
     */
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

        // The field to enter the data and corresponding label
        dataLabel = new JLabel("Data: ");
        insertElementData = new JTextField();
        topMiddleBox.add(dataLabel);
        topMiddleBox.add(insertElementData);

        // The field to enter the index and corresponding label
        indexLabel = new JLabel("Index: ");
        elementIndex = new JTextField();
        topRightBox.add(indexLabel);
        topRightBox.add(elementIndex);

        // The "enter" button
        enterButton = new JButton("Enter");
        topBox.setMaximumSize(new Dimension(800, 2));
        topBox.add(enterButton);

        oneBox.add(topBox);

        // The two other options - printing the list or closing the connection
        Box middleBox = Box.createHorizontalBox();
        printListButton = new JButton("Print List");
        closeConnectionButton = new JButton("Close Connection");
        middleBox.add(printListButton);
        middleBox.add(closeConnectionButton);

        oneBox.add(middleBox);

        // The area that the messages get printed on
        messagePrint = new JTextArea();
        messagePrint.setEditable(false);
        scrollPane = new JScrollPane(messagePrint);
        scrollPane.setPreferredSize(new Dimension(800, 10));
        oneBox.add(scrollPane);

        add(oneBox);


        ///////////////////////////////////////////////
        // Adding all the event handlers
        //////////////////////////////////////////////
        enterButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(ActionEvent event)
                    {
                        try {
                            // Gathering the data and sending it to the server
                            String elementData = insertElementData.getText();
                            int enteredIndex = Integer.parseInt(elementIndex.getText());
                            sendData(boxOption, elementData, enteredIndex);
                            insertElementData.setText("");
                            elementIndex.setText("");
                        } catch (Exception e) {
                            // In case the index is out of bounds
                            displayMessage("An error occurred, please try again");
                        }
                    }
                }
        );

        printListButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(ActionEvent event)
                    {
                        try {
                            // Sending the right info to get the list printed from the server
                            sendData(2, "", 0);
                        } catch (Exception e) {
                            displayMessage("An error occurred, please try again");
                        }
                    }
                }
        );

        userOption.addItemListener(
                new ItemListener() {

                    @Override
                    public void itemStateChanged(ItemEvent event) {
                        // Determine whether the item was selected
                        if (event.getStateChange() == ItemEvent.SELECTED) {
                            boxOption = userOption.getSelectedIndex();  // Update the internal index
                        }
                    }
                }
        );

        closeConnectionButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(ActionEvent event)
                    {
                        try {
                            // Sending the right data to close the connection
                            sendData(3, "", 0);
                            endConnection = true;   // Ending the connection
                        } catch (Exception e) {
                            displayMessage("An error occurred, please try again");
                        }
                    }
                }
        );
    }

    /**
     * Connects to the server and processes the connection/communication between client and server
     */
    public void runClient()
    {
        try // connect to server, get streams, process connection
        {
            connectToServer(); // create a Socket to make connection
            getStreams(); // get the input and output streams
            processConnection(); // process connection
        }
        catch (EOFException eofException)
        {
            displayMessage("Client terminated connection");
        }
        catch (IOException ioException)
        {
            ioException.printStackTrace();
        }
        finally
        {
            closeConnection(); // close connection
        }
    }

    /**
     * Connects to the server
     * @throws IOException
     */
    private void connectToServer() throws IOException
    {
        displayMessage("Attempting connection\n");

        // create Socket to make connection to server
        client = new Socket(InetAddress.getByName(chatServer), 23605);

        // display connection information
        displayMessage("Connected to: " +
                client.getInetAddress().getHostName());
    }

    /**
     * Gets the streams to be able to send and receive data
     * @throws IOException
     */
    private void getStreams() throws IOException
    {
        // set up output stream for objects
        output = new ObjectOutputStream(client.getOutputStream());
        output.flush(); // flush output buffer to send header information

        // set up input stream for objects
        input = new ObjectInputStream(client.getInputStream());

        displayMessage("Got I/O streams\n");
    }

    /**
     * Processes the connection with the server and displays any messages to the GUI window
     * @throws IOException
     */
    private void processConnection() throws IOException
    {

        do // process messages sent from server
        {
            try // read message and display it
            {
                message = (String) input.readObject(); // read new message
                displayMessage(message); // display message
            }
            catch (ClassNotFoundException classNotFoundException)
            {
                displayMessage("Unknown object type received");
            }

        } while (!endConnection);
    }

    /**
     * Closes all the streams and sockets
     */
    private void closeConnection()
    {
        displayMessage("Closing connection");

        try
        {
            output.close(); // close output stream
            input.close(); // close input stream
            client.close(); // close socket
        }
        catch (IOException ioException)
        {
            ioException.printStackTrace();
        }

        displayMessage("Connection has been closed. Please exit program");
    }

    /**
     * Sends a message to the server
     * @param option The option that is chosen
     * @param data The data to be sent
     * @param index The index of the list the data should be placed in
     */
    private void sendData(Integer option, String data, Integer index)
    {
        try // send object to server
        {
            output.writeObject(new String[]{option.toString(), data, index.toString()});
            output.flush(); // flush data to output
            displayMessage("Task finished");
        }
        catch (IOException ioException)
        {
            messagePrint.append("\nError writing object");
        }
    }

    /**
     * Displays the messages to the GUI
     * @param messageToDisplay
     */
    private void displayMessage(final String messageToDisplay)
    {
        SwingUtilities.invokeLater(
                new Runnable()
                {
                    public void run() // updates displayArea
                    {
                        if (!endConnection) {   // Replace the message if the connection is still up
                            messagePrint.setText(messageToDisplay);
                        } else {    // Just display that the connection has been closed else
                            messagePrint.setText("Connection has been closed. Please exit program");
                        }
                    }
                }
        );
    }

}
