/**
 *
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


    public Server() {
        list = new LinkedList();
    }

    public void runServer() {
        try {
            server = new ServerSocket(23605, 100);

            while (true) {
                try {
                    waitForConnection();
                    getStreams();
                    processConnection();
                } catch (EOFException eofException) {
                    throw eofException;
                } finally {
                    closeConnection();
                }



            }
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    private void displayList() {
        // Send the object to the client
        try {
            output.writeObject(list.getList());
            output.flush();
        } catch (IOException ioException) {
            throw new RuntimeException(ioException);
        }
    }

    private void waitForConnection() throws IOException
    {
        connection = server.accept(); // allow server to accept connection
    }


    private void getStreams() throws IOException
    {
        // set up output stream for objects
        output = new ObjectOutputStream(connection.getOutputStream());
        output.flush(); // flush output buffer to send header information

        // set up input stream for objects
        input = new ObjectInputStream(connection.getInputStream());
    }

    private void processConnection() throws IOException
    {
        String message = "Connection successful";
        sendData(message); // send connection successful message

        do // process messages sent from client
        {
            try // read message and display it
            {
                message = (String) input.readObject(); // read new message
            }
            catch (ClassNotFoundException classNotFoundException)
            {

            }

        } while (!message.equals("CLIENT>>> TERMINATE"));
    }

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

    private void sendData(String message)
    {
        try // send object to client
        {
            output.writeObject("SERVER>>> " + message);
            output.flush(); // flush output to client
        }
        catch (IOException ioException)
        {

        }
    }

}
