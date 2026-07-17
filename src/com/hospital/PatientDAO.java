package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class PatientDAO {

    // ================= ADD PATIENT =================
    public static void addPatient(Patient patient) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patient.getPatientId());
            ps.setString(2, patient.getName());
            ps.setInt(3, patient.getAge());
            ps.setString(4, patient.getGender());
            ps.setString(5, patient.getPhoneNumber());
            ps.setString(6, patient.getDisease());
            ps.setInt(7, patient.getBedNumber());

            ps.executeUpdate();

            System.out.println("Patient Saved to Database Successfully!");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // ================= VIEW PATIENTS =================
    public static void viewPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("-------------------------------------");
                System.out.println("Patient ID : " + rs.getInt("patient_id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Age        : " + rs.getInt("age"));
                System.out.println("Gender     : " + rs.getString("gender"));
                System.out.println("Phone      : " + rs.getString("phone"));
                System.out.println("Disease    : " + rs.getString("disease"));
                System.out.println("Bed Number : " + rs.getInt("bed_number"));
                System.out.println("-------------------------------------");

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public static java.sql.ResultSet getAllPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }
// ================= SEARCH PATIENT =================

    public static Patient searchPatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients WHERE patient_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Patient patient = new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("phone"),
                        rs.getString("disease"),
                        rs.getInt("bed_number")
                );

                con.close();

                return patient;

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }
    // ================= UPDATE PATIENT =================

    public static void updatePatient(Patient patient) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE patients SET name=?, age=?, gender=?, phone=?, disease=?, bed_number=? WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getPhoneNumber());
            ps.setString(5, patient.getDisease());
            ps.setInt(6, patient.getBedNumber());
            ps.setInt(7, patient.getPatientId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "Patient Updated Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Patient ID Not Found!"
                );

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}

