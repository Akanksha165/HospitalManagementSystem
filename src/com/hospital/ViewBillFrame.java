package com.hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewBillFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewBillFrame() {

        setTitle("View Bills");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("Bill ID");
        model.addColumn("Patient ID");
        model.addColumn("Consultation Fee");
        model.addColumn("Room Charge");
        model.addColumn("Medicine Charge");
        model.addColumn("Total Amount");

        table = new JTable(model);

        loadBills();

        add(new JScrollPane(table));

        setVisible(true);
    }

    private void loadBills() {

        try {

            ResultSet rs = BillDAO.getAllBills();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("bill_id"),
                        rs.getInt("patient_id"),
                        rs.getDouble("consultation_fee"),
                        rs.getDouble("room_charge"),
                        rs.getDouble("medicine_charge"),
                        rs.getDouble("total_amount")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}