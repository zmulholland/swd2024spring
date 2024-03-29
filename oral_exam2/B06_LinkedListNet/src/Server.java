/**
 *
 *
 * @author Zack Mulholland
 */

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
    private ServerSocket socket;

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

        try {
            socket = new ServerSocket(23605, 100);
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

}
