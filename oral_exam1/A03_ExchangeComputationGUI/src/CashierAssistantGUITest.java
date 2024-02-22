/**
 * Driver class for the CashierAssistantGUI. Creates an object, sets the size, and makes sure it exits when the user
 * hits the "X"
 *
 * @author Zack Mulholland
 */

import javax.swing.JFrame;
public class CashierAssistantGUITest {
    /**
     * Main method which creates a GUI object, sets the size, and makes sure it closes when the user hits the "X"
     * @param args
     */
    public static void main(String[] args) {
        CashierAssistantGUI assistant = new CashierAssistantGUI();
        assistant.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        assistant.setSize(800, 500);
        assistant.setVisible(true);
    }
}
