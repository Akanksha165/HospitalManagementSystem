package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;


public class BillDAO {

    // Add Bill
    public static void addBill(Bill bill) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bills VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bill.getBillId());
            ps.setInt(2, bill.getPatientId());
            ps.setDouble(3, bill.getConsultationFee());
            ps.setDouble(4, bill.getRoomCharge());
            ps.setDouble(5, bill.getMedicineCharge());
            ps.setDouble(6, bill.getTotalAmount());

            int rows = ps.executeUpdate();

            System.out.println("Rows Inserted = " + rows);

            if (rows > 0) {
                System.out.println("Bill Saved Successfully!");
            } else {
                System.out.println("Bill Not Saved!");
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // View Bills
    public static void viewBills() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bills";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("--------------------------------------");
                System.out.println("Bill ID          : " + rs.getInt("bill_id"));
                System.out.println("Patient ID       : " + rs.getInt("patient_id"));
                System.out.println("Consultation Fee : ₹" + rs.getDouble("consultation_fee"));
                System.out.println("Room Charge      : ₹" + rs.getDouble("room_charge"));
                System.out.println("Medicine Charge  : ₹" + rs.getDouble("medicine_charge"));
                System.out.println("Total Amount     : ₹" + rs.getDouble("total_amount"));
                System.out.println("--------------------------------------");

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public static ResultSet getAllBills() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bills";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }
    // ================= UPDATE BILL =================

    public static void updateBill(Bill bill) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bills SET patient_id=?, consultation_fee=?, room_charge=?, medicine_charge=?, total_amount=? WHERE bill_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bill.getPatientId());
            ps.setDouble(2, bill.getConsultationFee());
            ps.setDouble(3, bill.getRoomCharge());
            ps.setDouble(4, bill.getMedicineCharge());
            ps.setDouble(5, bill.getTotalAmount());
            ps.setInt(6, bill.getBillId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "Bill Updated Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Bill ID Not Found!"
                );

            }

            con.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }
}