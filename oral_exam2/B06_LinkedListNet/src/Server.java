/**
 * Contains a default constructor and one public method
 *
 * @author Zack Mulholland
 */

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    /**
     * The output stream to the client
     */
    private ObjectOutputStream output;

    /**
     * The input stream from the client
     */
    private ObjectInputStream input;

    /**
     * The server socket
     */
    private ServerSocket server;

    /**
     * The connection to the client
     */
    private Socket connection;

    /**
     * LinkedList that the server holds for the client
     */
    private final LinkedList list;

    /**
     * Default constructor that initializes a linked list
     */
    public Server() {
        list = new LinkedList();
    }

    /**
     * Runs the server in four steps - finds the connection, gets the streams, processes the connection,
     * and closes the connection
     */
    public void runServer() {
        try {
            server = new ServerSocket(23605, 100);

            try {
                waitForConnection();
                getStreams();
                processConnection();
            } catch (EOFException eofException) {
                throw eofException;
            } finally {
                closeConnection();
            }

        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Connects to the client
     * @throws IOException
     */
    private void waitForConnection() throws IOException
    {
        connection = server.accept(); // allow server to accept connection
    }


    /**
     * Creates the streams that are linked to the client
     * @throws IOException
     */
    private void getStreams() throws IOException
    {
        // set up output stream for objects
        output = new ObjectOutputStream(connection.getOutputStream());
        output.flush(); // flush output buffer to send header information

        // set up input stream for objects
        input = new ObjectInputStream(connection.getInputStream());
    }

    /**
     * Processing everything that comes from the client. Everything comes in a string array with three elements
     * @throws IOException
     */
    private void processConnection() throws IOException
    {
        String message = "Connection successful";
        sendData(message); // send connection successful message
        boolean leaveLoop = false;

        do // process messages sent from client
        {
            try // read message and display it
            {
                // The data comes in string arrays of three elements. For element 0:
                // "0" = insert
                // "1" = delete
                // "2" = print list
                // "3" = close connection
                String[] object = (String[]) input.readObject(); // read new message
                if (object[0].equals("0")) {
                    list.insert(new Node(object[1]), Integer.parseInt(object[2]));
                }  else if (object[0].equals("1")) {
                    list.delete(Integer.parseInt(object[2]));
                } else if (object[0].equals("2")) {
                    sendData("Printing List:\n" + list.getList());
                } else if (object[0].equals("3")) {
                    leaveLoop = true;  // Leave the loop
                }

            }
            catch (ClassNotFoundException classNotFoundException)
            {

            } catch (Exception e) {
                sendData("An error occurred, please try again");
            }

        } while (!leaveLoop);
    }

    /**
     * Ends the connection with the client
     */
    private void closeConnection()
    {
        try
        {
            output.close(); // close output stream
            input.close(); // close input stream
            connection.close(); // close socket
        }
        catch (IOException ioException)
        {
            ioException.printStackTrace();
        }
    }

    /**
     * Sends data to the client to be processed
     * @param message
     */
    private void sendData(String message) {
        // Send the object to the client
        try {
            output.writeObject(message);
            output.flush();
        } catch (IOException ioException) {
            throw new RuntimeException(ioException);
        }
    }
}
