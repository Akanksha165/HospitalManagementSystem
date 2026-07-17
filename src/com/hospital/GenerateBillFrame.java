package com.hospital;

import javax.swing.*;
import java.awt.*;

public class GenerateBillFrame extends JFrame {

    private JTextField billIdField;
    private JTextField patientIdField;
    private JTextField consultationFeeField;
    private JTextField roomChargeField;
    private JTextField medicineChargeField;

    public GenerateBillFrame() {

        setTitle("Generate Bill");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6,2,10,10));

        add(new JLabel("Bill ID"));
        billIdField = new JTextField();
        add(billIdField);

        add(new JLabel("Patient ID"));
        patientIdField = new JTextField();
        add(patientIdField);

        add(new JLabel("Consultation Fee"));
        consultationFeeField = new JTextField();
        add(consultationFeeField);

        add(new JLabel("Room Charge"));
        roomChargeField = new JTextField();
        add(roomChargeField);

        add(new JLabel("Medicine Charge"));
        medicineChargeField = new JTextField();
        add(medicineChargeField);

        JButton generateButton = new JButton("Generate Bill");
        add(new JLabel());
        add(generateButton);

        generateButton.addActionListener(e -> generateBill());

        setVisible(true);
    }

    private void generateBill() {

        try {

            int billId = Integer.parseInt(billIdField.getText());
            int patientId = Integer.parseInt(patientIdField.getText());

            double consultationFee = Double.parseDouble(consultationFeeField.getText());
            double roomCharge = Double.parseDouble(roomChargeField.getText());
            double medicineCharge = Double.parseDouble(medicineChargeField.getText());

            Bill bill = new Bill(
                    billId,
                    patientId,
                    consultationFee,
                    roomCharge,
                    medicineCharge
            );

            BillDAO.addBill(bill);

            JOptionPane.showMessageDialog(this,
                    "Bill Generated Successfully!");

            dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

        }

    }

}