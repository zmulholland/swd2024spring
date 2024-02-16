import javax.swing.JFrame;
public class CashierAssistantGUITest {
    public static void main(String[] args) {
        CashierAssistantGUI assistant = new CashierAssistantGUI();
        assistant.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        assistant.setSize(1150, 250);
        assistant.setVisible(true);
    }
}
