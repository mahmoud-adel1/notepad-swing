import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ChatArea extends JPanel implements TopControlBarListener{

    private JTextArea jTextArea;
    private JScrollPane jScrollPane;
    private JTextField jTextField;
    JButton jButton;

    public ChatArea() {
        jTextArea = new JTextArea();
        jTextArea.setFont(new Font("Arial", Font.BOLD, 30));
        jScrollPane = new JScrollPane(jTextArea);

        jTextField = new JTextField();
        jButton = new JButton("Send");

        BorderLayout borderLayout1 = new BorderLayout();
        JPanel jPanel4 = new JPanel();
        jPanel4.setLayout(borderLayout1);
        jPanel4.add(jTextField, BorderLayout.CENTER);
        jPanel4.add(jButton, BorderLayout.EAST);
        jTextField.addActionListener(e->sendMessage());
        jButton.addActionListener(e->sendMessage());

        BorderLayout borderLayout2 = new BorderLayout();
        this.setLayout(borderLayout2);
        this.add(jScrollPane, BorderLayout.CENTER);
        this.add(jPanel4, BorderLayout.SOUTH);
    }

    public void sendMessage() {
        jTextArea.append(jTextField.getText() + "\n");
        jTextField.setText("");
    }


    @Override
    public void pressed(String buttonName) {
        switch (buttonName) {
            case "Open" -> openFile();
            case "Save" -> saveFile();
            case "Clear" -> clearFile();
        }
    }

    private void clearFile() {
        jTextArea.setText("");
    }

    private void saveFile() {
        JFileChooser jFileChooser = new JFileChooser();
        int option = jFileChooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = jFileChooser.getSelectedFile();
            try {
                String content = jTextArea.getText();
                Files.write(file.toPath(), content.getBytes());
            } catch (IOException e) {
                System.out.println(e.getMessage());
                JOptionPane.showMessageDialog(this, "Error while saving file");
            }
        }

    }

    public void openFile() {
        JFileChooser jFileChooser = new JFileChooser();
        int option = jFileChooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = jFileChooser.getSelectedFile();
            try {
                String content = new String(Files.readAllBytes(file.toPath()));
                jTextArea.setText(content);
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
                JOptionPane.showMessageDialog(this, "Error while read file");
            }
        }
    }

    public void clear() {
        jTextArea.setText("");
    }

}
