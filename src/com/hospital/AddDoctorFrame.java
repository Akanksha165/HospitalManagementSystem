package com.hospital;

import javax.swing.*;
import java.awt.*;

public class AddDoctorFrame extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField specializationField;
    private JTextField experienceField;

    public AddDoctorFrame() {

        setTitle("Add Doctor");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Doctor ID"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Doctor Name"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Specialization"));
        specializationField = new JTextField();
        add(specializationField);

        add(new JLabel("Experience"));
        experienceField = new JTextField();
        add(experienceField);

        JButton saveButton = new JButton("Save");
        add(new JLabel());
        add(saveButton);

        saveButton.addActionListener(e -> saveDoctor());

        setVisible(true);
    }

    private void saveDoctor() {

        try {

            int doctorId = Integer.parseInt(idField.getText());
            String doctorName = nameField.getText();
            String specialization = specializationField.getText();
            int experience = Integer.parseInt(experienceField.getText());

            Doctor doctor = new Doctor(
                    doctorId,
                    doctorName,
                    specialization,
                    experience
            );

            DoctorDAO.addDoctor(doctor);

            JOptionPane.showMessageDialog(this,
                    "Doctor Added Successfully!");

            dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

        }

    }

}