/**
 * Contains a main method that creates and runs a client
 *
 * @author Zack Mulholland
 */

import javax.swing.*;

public class ClientTest {
    /**
     * Main method that creates and runs a client
     * @param args
     */
    public static void main(String[] args) {
        Client client = new Client("127.0.0.1");
        client.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        client.setSize(400, 400);
        client.setVisible(true);

        client.runClient();
    }
}
