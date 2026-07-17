package com.hospital;

import javax.swing.*;
import java.awt.*;

public class AddAppointmentFrame extends JFrame {

    private JTextField appointmentIdField;
    private JTextField patientIdField;
    private JTextField doctorIdField;
    private JTextField dateField;
    private JTextField timeField;

    public AddAppointmentFrame() {

        setTitle("Book Appointment");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Appointment ID"));
        appointmentIdField = new JTextField();
        add(appointmentIdField);

        add(new JLabel("Patient ID"));
        patientIdField = new JTextField();
        add(patientIdField);

        add(new JLabel("Doctor ID"));
        doctorIdField = new JTextField();
        add(doctorIdField);

        add(new JLabel("Appointment Date"));
        dateField = new JTextField();
        add(dateField);

        add(new JLabel("Appointment Time"));
        timeField = new JTextField();
        add(timeField);

        JButton bookButton = new JButton("Book Appointment");
        add(new JLabel());
        add(bookButton);

        bookButton.addActionListener(e -> bookAppointment());

        setVisible(true);
    }

    private void bookAppointment() {

        try {

            int appointmentId = Integer.parseInt(appointmentIdField.getText());
            int patientId = Integer.parseInt(patientIdField.getText());
            int doctorId = Integer.parseInt(doctorIdField.getText());

            String date = dateField.getText();
            String time = timeField.getText();

            Appointment appointment = new Appointment(
                    appointmentId,
                    patientId,
                    doctorId,
                    date,
                    time,
                    "Scheduled"
            );

            AppointmentDAO.addAppointment(appointment);

            JOptionPane.showMessageDialog(this,
                    "Appointment Booked Successfully!");

            dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

        }

    }

}