package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class DoctorDAO {

    // Add Doctor
    public static void addDoctor(Doctor doctor) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO doctors VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, doctor.getDoctorId());
            ps.setString(2, doctor.getDoctorName());
            ps.setString(3, doctor.getSpecialization());
            ps.setInt(4, doctor.getExperience());

            ps.executeUpdate();

            System.out.println("Doctor Saved Successfully!");

            con.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

    // View Doctors
    public static void viewDoctors() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM doctors";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("--------------------------------");
                System.out.println("Doctor ID      : " + rs.getInt("doctor_id"));
                System.out.println("Doctor Name    : " + rs.getString("doctor_name"));
                System.out.println("Specialization : " + rs.getString("specialization"));
                System.out.println("Experience     : " + rs.getInt("experience"));
                System.out.println("--------------------------------");

            }

            con.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }
    public static ResultSet getAllDoctors() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM doctors";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }
    // ================= UPDATE DOCTOR =================

    public static void updateDoctor(Doctor doctor) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE doctors SET doctor_name=?, specialization=?, experience=? WHERE doctor_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, doctor.getDoctorName());
            ps.setString(2, doctor.getSpecialization());
            ps.setInt(3, doctor.getExperience());
            ps.setInt(4, doctor.getDoctorId());

            int rows = ps.executeUpdate();

            if(rows > 0){

                JOptionPane.showMessageDialog(
                        null,
                        "Doctor Updated Successfully!"
                );

            }

            else{

                JOptionPane.showMessageDialog(
                        null,
                        "Doctor ID Not Found!"
                );

            }

            con.close();

        }

        catch(Exception e){

            e.printStackTrace();

        }

    }
}