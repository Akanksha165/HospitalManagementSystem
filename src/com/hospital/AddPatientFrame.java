package com.hospital;

import javax.swing.*;
import java.awt.*;

public class AddPatientFrame extends JFrame {

    private JTextField idField, nameField, ageField, genderField, phoneField, diseaseField;

    public AddPatientFrame() {

        setTitle("Add Patient");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));

        add(new JLabel("Patient ID"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Name"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Age"));
        ageField = new JTextField();
        add(ageField);

        add(new JLabel("Gender"));
        genderField = new JTextField();
        add(genderField);

        add(new JLabel("Phone"));
        phoneField = new JTextField();
        add(phoneField);

        add(new JLabel("Disease"));
        diseaseField = new JTextField();
        add(diseaseField);

        JButton saveButton = new JButton("Save");
        add(new JLabel());
        add(saveButton);

        saveButton.addActionListener(e -> savePatient());
        idField.addActionListener(e -> nameField.requestFocus());

        nameField.addActionListener(e -> ageField.requestFocus());

        ageField.addActionListener(e -> genderField.requestFocus());

        genderField.addActionListener(e -> phoneField.requestFocus());

        phoneField.addActionListener(e -> diseaseField.requestFocus());

        diseaseField.addActionListener(e -> saveButton.doClick());git --version

        setVisible(true);
    }

    private void savePatient() {

        try {

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderField.getText();
            String phone = phoneField.getText();
            String disease = diseaseField.getText();

            int bedNumber = 1;

            Patient patient = new Patient(
                    id,
                    name,
                    age,
                    gender,
                    phone,
                    disease,
                    bedNumber
            );

            PatientDAO.addPatient(patient);

            JOptionPane.showMessageDialog(this,
                    "Patient Added Successfully!");

            dispose();

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

        }

    }

}