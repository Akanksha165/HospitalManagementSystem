package com.hospital;

import javax.swing.*;
import java.awt.*;

public class SearchPatientFrame extends JFrame {

    private JTextField patientIdField;

    public SearchPatientFrame() {

        setTitle("updatePatient");
        setSize(450, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(8,1,10,10));

        JLabel title = new JLabel("updatePatient", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        patientIdField = new JTextField();

        JButton searchButton = new JButton("Search");

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        searchButton.addActionListener(e -> {

            try {

                int patientId = Integer.parseInt(patientIdField.getText());

                Patient patient = PatientDAO.searchPatient(patientId);

                if(patient != null){

                    resultArea.setText(
                            "Patient ID : " + patient.getPatientId() +
                                    "\n\nName : " + patient.getName() +
                                    "\nAge : " + patient.getAge() +
                                    "\nGender : " + patient.getGender() +
                                    "\nPhone : " + patient.getPhoneNumber() +
                                    "\nDisease : " + patient.getDisease() +
                                    "\nBed Number : " + patient.getBedNumber()
                    );

                }else{

                    resultArea.setText("Patient Not Found!");

                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(this,"Enter Valid Patient ID");

            }

        });

        add(title);
        add(new JLabel("Enter Patient ID"));
        add(patientIdField);
        add(searchButton);
        add(new JScrollPane(resultArea));

        setVisible(true);

    }

}