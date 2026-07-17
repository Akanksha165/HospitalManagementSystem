package com.hospital;

import javax.swing.*;
import java.awt.*;

public class UpdateAppointmentFrame extends JFrame {

    JTextField appointmentIdField;
    JTextField patientIdField;
    JTextField doctorIdField;
    JTextField dateField;
    JTextField timeField;
    JTextField statusField;

    public UpdateAppointmentFrame() {

        setTitle("Update Appointment");

        setSize(500, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(new JLabel("Appointment ID"));
        appointmentIdField = new JTextField();
        panel.add(appointmentIdField);

        panel.add(new JLabel("Patient ID"));
        patientIdField = new JTextField();
        panel.add(patientIdField);

        panel.add(new JLabel("Doctor ID"));
        doctorIdField = new JTextField();
        panel.add(doctorIdField);

        panel.add(new JLabel("Appointment Date"));
        dateField = new JTextField();
        panel.add(dateField);

        panel.add(new JLabel("Appointment Time"));
        timeField = new JTextField();
        panel.add(timeField);

        panel.add(new JLabel("Status"));
        statusField = new JTextField();
        panel.add(statusField);

        JButton updateButton = new JButton("Update Appointment");

        panel.add(new JLabel());
        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(e -> updateAppointment());

        setVisible(true);

    }

    private void updateAppointment() {

        try {

            Appointment appointment = new Appointment(

                    Integer.parseInt(appointmentIdField.getText()),
                    Integer.parseInt(patientIdField.getText()),
                    Integer.parseInt(doctorIdField.getText()),
                    dateField.getText(),
                    timeField.getText(),
                    statusField.getText()

            );

            AppointmentDAO.updateAppointment(appointment);

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Enter Valid Details!"
            );

        }

    }

}