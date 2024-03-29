import javax.swing.*;

public class MainTest {
    public static void main(String[] args) {
        Client client = new Client("");
        client.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        client.setSize(800, 600);
        client.setVisible(true);
    }
}
