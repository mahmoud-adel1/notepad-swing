import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TextEditor extends JFrame {
    public TextEditor(String title) throws HeadlessException {
        this.setTitle(title);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setMinimumSize(new Dimension(700, 600));
        this.setLocationRelativeTo(null);
        Container container = this.getContentPane();

        ChatArea chatArea = new ChatArea();
        TopControlBar topControlBar = new TopControlBar(new String[]{"Open", "Save", "Clear"},chatArea);
        topControlBar.addControlBarListener(chatArea);

        this.setLayout(new BorderLayout());
        container.add(topControlBar, BorderLayout.NORTH);
        container.add(chatArea, BorderLayout.CENTER);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int option = JOptionPane.showConfirmDialog(
                        TextEditor.this,
                        "Do you want to exit?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }
}
