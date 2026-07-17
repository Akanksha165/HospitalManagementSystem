package com.hospital;

import javax.swing.*;
import java.awt.*;

public class UpdateBillFrame extends JFrame {

    JTextField billIdField;
    JTextField patientIdField;
    JTextField consultationField;
    JTextField roomField;
    JTextField medicineField;

    public UpdateBillFrame() {

        setTitle("Update Bill");

        setSize(450, 420);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6,2,10,10));

        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(new JLabel("Bill ID"));
        billIdField = new JTextField();
        panel.add(billIdField);

        panel.add(new JLabel("Patient ID"));
        patientIdField = new JTextField();
        panel.add(patientIdField);

        panel.add(new JLabel("Consultation Fee"));
        consultationField = new JTextField();
        panel.add(consultationField);

        panel.add(new JLabel("Room Charge"));
        roomField = new JTextField();
        panel.add(roomField);

        panel.add(new JLabel("Medicine Charge"));
        medicineField = new JTextField();
        panel.add(medicineField);

        JButton updateButton = new JButton("Update Bill");

        panel.add(new JLabel());
        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(e -> updateBill());

        setVisible(true);

    }

    private void updateBill() {

        try {

            Bill bill = new Bill(

                    Integer.parseInt(billIdField.getText()),
                    Integer.parseInt(patientIdField.getText()),
                    Double.parseDouble(consultationField.getText()),
                    Double.parseDouble(roomField.getText()),
                    Double.parseDouble(medicineField.getText())

            );

            BillDAO.updateBill(bill);

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Enter Valid Details!"
            );

        }

    }

}