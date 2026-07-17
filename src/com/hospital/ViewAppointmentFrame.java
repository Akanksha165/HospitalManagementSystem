package com.hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewAppointmentFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewAppointmentFrame() {

        setTitle("View Appointments");
        setSize(800, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("Appointment ID");
        model.addColumn("Patient ID");
        model.addColumn("Doctor ID");
        model.addColumn("Date");
        model.addColumn("Time");
        model.addColumn("Status");

        table = new JTable(model);

        loadAppointments();

        add(new JScrollPane(table));

        setVisible(true);
    }

    private void loadAppointments() {

        try {

            ResultSet rs = AppointmentDAO.getAllAppointments();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("appointment_id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("appointment_date"),
                        rs.getString("appointment_time"),
                        rs.getString("status")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}