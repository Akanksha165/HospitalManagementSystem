package com.hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewPatientFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewPatientFrame() {

        setTitle("View Patients");
        setSize(800,500);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("Patient ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Gender");
        model.addColumn("Phone");
        model.addColumn("Disease");
        model.addColumn("Bed");

        table = new JTable(model);

        loadPatients();

        add(new JScrollPane(table));

        setVisible(true);
    }

    private void loadPatients() {

        try {

            ResultSet rs = PatientDAO.getAllPatients();

            while(rs.next()){

                model.addRow(new Object[]{

                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("phone"),
                        rs.getString("disease"),
                        rs.getInt("bed_number")

                });

            }

        } catch (Exception e){

            e.printStackTrace();

        }

    }

}