/**
 *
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

    private ObjectOutputStream output; // output stream to server
    private ObjectInputStream input; // input stream from server
    private String message = ""; // message from server
    private String chatServer; // host server for this application
    private Socket client; // socket to communicate with server

    /**
     * Variable that determines when the connection will end
     */
    private boolean endConnection = false;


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

        // The two other options- printing the list or closing the connection
        Box middleBox = Box.createHorizontalBox();
        printListButton = new JButton("Print List");
        closeConnectionButton = new JButton("Close Connection");
        middleBox.add(printListButton);
        middleBox.add(closeConnectionButton);

        oneBox.add(middleBox);

        // The area that the messages get printed on
        messagePrint = new JTextArea();
        messagePrint.setEditable(false);
        messagePrint.setPreferredSize(new Dimension(800, 10));
        oneBox.add(messagePrint);

        add(oneBox);


        ///////////////////////////////////////////////
        // Adding all the event handlers
        //////////////////////////////////////////////
        enterButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(ActionEvent event)
                    {
                        try {
                            String elementData = insertElementData.getText();
                            int enteredIndex = Integer.parseInt(elementIndex.getText());
                            sendData(boxOption, elementData, enteredIndex);
                            insertElementData.setText("");
                            elementIndex.setText("");
                        } catch (Exception e) {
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
                        // determine whether item selected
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
                            sendData(3, "", 0);
                            endConnection = true;   // Ending the connection
                        } catch (Exception e) {
                            displayMessage("An error occurred, please try again");
                        }
                    }
                }
        );
    }

    // connect to server and process messages from server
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

    // connect to server
    private void connectToServer() throws IOException
    {
        displayMessage("Attempting connection\n");

        // create Socket to make connection to server
        client = new Socket(InetAddress.getByName(chatServer), 23605);

        // display connection information
        displayMessage("Connected to: " +
                client.getInetAddress().getHostName());
    }

    // get streams to send and receive data
    private void getStreams() throws IOException
    {
        // set up output stream for objects
        output = new ObjectOutputStream(client.getOutputStream());
        output.flush(); // flush output buffer to send header information

        // set up input stream for objects
        input = new ObjectInputStream(client.getInputStream());

        displayMessage("Got I/O streams\n");
    }

    // process connection with server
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

    // close streams and socket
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

    // send message to server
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

    // manipulates displayArea in the event-dispatch thread
    private void displayMessage(final String messageToDisplay)
    {
        /* SwingUtilities.invokeLater(
                new Runnable()
                {
                    public void run() // updates displayArea
                    {
                        messagePrint.append(messageToDisplay);
                    }
                }
        ); */

        messagePrint.setText(messageToDisplay);
    }

}
