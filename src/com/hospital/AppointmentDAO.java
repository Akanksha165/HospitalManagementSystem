package com.hospital;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;




public class AppointmentDAO {

    // Add Appointment
    public static void addAppointment(Appointment appointment) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO appointments VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, appointment.getAppointmentId());
            ps.setInt(2, appointment.getPatientId());
            ps.setInt(3, appointment.getDoctorId());
            ps.setString(4, appointment.getAppointmentDate());
            ps.setString(5, appointment.getAppointmentTime());
            ps.setString(6, appointment.getStatus());

            int rows = ps.executeUpdate();

            System.out.println("Rows Inserted = " + rows);

            if (rows > 0) {
                System.out.println("Appointment Saved Successfully!");
            } else {
                System.out.println("Appointment Not Saved!");
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // View Appointments
    public static void viewAppointments() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM appointments";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("---------------------------------------");
                System.out.println("Appointment ID : " + rs.getInt("appointment_id"));
                System.out.println("Patient ID     : " + rs.getInt("patient_id"));
                System.out.println("Doctor ID      : " + rs.getInt("doctor_id"));
                System.out.println("Date           : " + rs.getString("appointment_date"));
                System.out.println("Time           : " + rs.getString("appointment_time"));
                System.out.println("Status         : " + rs.getString("status"));
                System.out.println("---------------------------------------");

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // Get All Appointments
    public static ResultSet getAllAppointments() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM appointments";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }
    // ================= UPDATE APPOINTMENT =================

    public static void updateAppointment(Appointment appointment) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE appointments SET patient_id=?, doctor_id=?, appointment_date=?, appointment_time=?, status=? WHERE appointment_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setString(3, appointment.getAppointmentDate());
            ps.setString(4, appointment.getAppointmentTime());
            ps.setString(5, appointment.getStatus());
            ps.setInt(6, appointment.getAppointmentId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "Appointment Updated Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Appointment ID Not Found!"
                );

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}