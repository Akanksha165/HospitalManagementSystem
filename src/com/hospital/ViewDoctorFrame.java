package com.hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewDoctorFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewDoctorFrame() {

        setTitle("View Doctors");
        setSize(700,400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("Doctor ID");
        model.addColumn("Doctor Name");
        model.addColumn("Specialization");
        model.addColumn("Experience");

        table = new JTable(model);

        loadDoctors();

        add(new JScrollPane(table));

        setVisible(true);

    }

    private void loadDoctors() {

        try {

            ResultSet rs = DoctorDAO.getAllDoctors();

            while(rs.next()){

                model.addRow(new Object[]{

                        rs.getInt("doctor_id"),
                        rs.getString("doctor_name"),
                        rs.getString("specialization"),
                        rs.getInt("experience")

                });

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

    }

}