package com.hospital;

import javax.swing.*;
import java.awt.*;

public class UpdatePatientFrame extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField ageField;
    JTextField genderField;
    JTextField phoneField;
    JTextField diseaseField;
    JTextField bedField;

    public UpdatePatientFrame() {

        setTitle("Update Patient");

        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(8,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(new JLabel("Patient ID"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Name"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Age"));
        ageField = new JTextField();
        panel.add(ageField);

        panel.add(new JLabel("Gender"));
        genderField = new JTextField();
        panel.add(genderField);

        panel.add(new JLabel("Phone"));
        phoneField = new JTextField();
        panel.add(phoneField);

        panel.add(new JLabel("Disease"));
        diseaseField = new JTextField();
        panel.add(diseaseField);

        panel.add(new JLabel("Bed Number"));
        bedField = new JTextField();
        panel.add(bedField);

        JButton updateButton = new JButton("Update Patient");

        panel.add(new JLabel());
        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(e -> updatePatient());

        setVisible(true);
    }

    private void updatePatient() {

        try {

            int id = Integer.parseInt(idField.getText());

            String name = nameField.getText();

            int age = Integer.parseInt(ageField.getText());

            String gender = genderField.getText();

            String phone = phoneField.getText();

            String disease = diseaseField.getText();

            int bed = Integer.parseInt(bedField.getText());

            Patient patient = new Patient(
                    id,
                    name,
                    age,
                    gender,
                    phone,
                    disease,
                    bed
            );

            PatientDAO.updatePatient(patient);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Enter Valid Details!"
            );

        }

    }

}