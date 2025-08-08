import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TopControlBar extends JPanel {
    public List<TopControlBarListener> listeners;

    public TopControlBar(String[] buttonNames,ChatArea chatArea) {
        FlowLayout flowLayout = new FlowLayout(FlowLayout.LEFT);
        this.setLayout(flowLayout);
        listeners = new ArrayList<>();
        for (String buttonName : buttonNames) {
            JButton button = new JButton(buttonName);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    for (TopControlBarListener listener : listeners) {
                        listener.pressed(buttonName);
                    }
                }
            });
            this.add(button);
        }
    }

    public void addControlBarListener(TopControlBarListener listener) {
        listeners.add(listener);
    }
}
