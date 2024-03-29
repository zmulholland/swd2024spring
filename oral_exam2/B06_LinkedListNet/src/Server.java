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


    public Server() {
        try {
            socket = new ServerSocket(23605, 100);
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

}
