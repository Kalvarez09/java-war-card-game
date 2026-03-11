package view;

import controller.GameManager;

import javax.swing.*;
import java.awt.*;

public class StatusPanel extends JPanel {
    private JLabel roundLabel;

    public StatusPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER));
        roundLabel = new JLabel("Round: 0");
        roundLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(roundLabel);
    }

    public void updateStatus(GameManager gameManager) {
        roundLabel.setText("Round: " + gameManager.getRoundCount());
    }
}
