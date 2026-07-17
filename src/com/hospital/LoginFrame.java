package com.hospital;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JCheckBox showPassword;

    public LoginFrame() {

        setTitle("Hospital Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);   // Opens in Full Screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.WHITE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ================= TITLE =================

        JLabel title = new JLabel("🏥 Hospital Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        // ================= SUBTITLE =================

        JLabel subtitle = new JLabel("Administrator Login");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitle.setForeground(Color.GRAY);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 1;
        add(subtitle, gbc);

        gbc.gridwidth = 1;

        // ================= USERNAME =================

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(userLabel, gbc);

        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        gbc.gridx = 1;
        add(usernameField, gbc);

        // ================= PASSWORD =================

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(passLabel, gbc);

        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        gbc.gridx = 1;
        add(passwordField, gbc);

        // ================= SHOW PASSWORD =================

        showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(Color.WHITE);
        showPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        gbc.gridx = 1;
        gbc.gridy = 4;
        add(showPassword, gbc);

        showPassword.addActionListener(e -> {

            if(showPassword.isSelected()){

                passwordField.setEchoChar((char)0);

            }else{

                passwordField.setEchoChar('•');

            }

        });

        // ================= LOGIN BUTTON =================

        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.setBackground(new Color(0,120,215));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(loginButton, gbc);

        // ================= FOOTER =================

        JLabel footer = new JLabel("Developed by Akanksha Bejjani");
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setForeground(Color.GRAY);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        gbc.gridy = 6;
        add(footer, gbc);

        // ================= ENTER KEY =================

        usernameField.addActionListener(e ->
                passwordField.requestFocusInWindow());

        passwordField.addActionListener(e ->
                loginButton.doClick());

        // ================= LOGIN =================

        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = String.valueOf(passwordField.getPassword());

            if(username.equals("admin") && password.equals("admin123")){

                JOptionPane.showMessageDialog(this,
                        "Login Successful");

                dispose();

                new DashboardFrame();

            }else{

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password");

                passwordField.setText("");
                usernameField.requestFocusInWindow();

            }

        });

        SwingUtilities.invokeLater(() ->
                usernameField.requestFocusInWindow());

        setVisible(true);

    }

}