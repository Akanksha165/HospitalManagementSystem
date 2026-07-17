package com.hospital;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ModuleCard extends RoundedPanel {

    public ModuleCard(String title, String icon,
                      JButton button1,
                      JButton button2,
                      JButton button3) {

        super(25);

        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // Bigger card
        setPreferredSize(new Dimension(420, 500));

        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(15, 15, 15, 15);

        // ================= ICON =================

        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));

        gbc.gridy = 0;
        add(iconLabel, gbc);

        // ================= TITLE =================

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0,120,215));

        gbc.gridy = 1;
        add(titleLabel, gbc);

        // ================= BUTTON 1 =================

        // Button 1
        styleButton(button1);
        gbc.gridy = 2;
        add(button1, gbc);

// Button 2
        styleButton(button2);
        gbc.gridy = 3;
        add(button2, gbc);

// Button 3
        styleButton(button3);
        gbc.gridy = 4;
        add(button3, gbc);

        // Extra empty space at bottom
        gbc.gridy = 4;
        gbc.weighty = 1;
        add(Box.createVerticalGlue(), gbc);
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Segoe UI", Font.BOLD, 16));

        button.setPreferredSize(new Dimension(260, 55));

        button.setBackground(new Color(0, 120, 215));
        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Center the text
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setVerticalAlignment(SwingConstants.CENTER);

        // Remove extra padding
        button.setMargin(new Insets(-2, 0, 2, 0));

    }
}