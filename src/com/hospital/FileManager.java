package com.hospital;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    // ================= SAVE PATIENT =================
    public static void savePatient(String data) {

        try {
            FileWriter writer = new FileWriter("patients.txt", true);
            writer.write(data);
            writer.write("\n");
            writer.close();

        } catch (IOException e) {
            System.out.println("Error Saving Patient!");
        }
    }

    // ================= LOAD PATIENTS =================
    public static void loadPatients(ArrayList<Patient> patients) {

        File file = new File("patients.txt");

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String gender = data[3];
                String phone = data[4];
                String disease = data[5];
                int bed = Integer.parseInt(data[6]);

                Patient patient = new Patient(
                        id,
                        name,
                        age,
                        gender,
                        phone,
                        disease,
                        bed
                );

                patients.add(patient);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Error Loading Patients!");
        }
    }

    // ================= SAVE DOCTOR =================
    public static void saveDoctor(String data) {

        try {

            FileWriter writer = new FileWriter("doctors.txt", true);
            writer.write(data);
            writer.write("\n");
            writer.close();

        } catch (IOException e) {

            System.out.println("Error Saving Doctor!");
        }
    }

    // ================= LOAD DOCTORS =================
    public static void loadDoctors(ArrayList<Doctor> doctors) {

        File file = new File("doctors.txt");

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int doctorId = Integer.parseInt(data[0]);
                String doctorName = data[1];
                String specialization = data[2];
                int experience = Integer.parseInt(data[3]);

                Doctor doctor = new Doctor(
                        doctorId,
                        doctorName,
                        specialization,
                        experience
                );

                doctors.add(doctor);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Error Loading Doctors!");
        }
    }

    // ================= SAVE APPOINTMENT =================
    public static void saveAppointment(String data) {

        try {

            FileWriter writer = new FileWriter("appointments.txt", true);
            writer.write(data);
            writer.write("\n");
            writer.close();

        } catch (IOException e) {

            System.out.println("Error Saving Appointment!");
        }
    }

    // ================= LOAD APPOINTMENTS =================
    public static void loadAppointments(ArrayList<Appointment> appointments) {

        File file = new File("appointments.txt");

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int appointmentId = Integer.parseInt(data[0]);
                int patientId = Integer.parseInt(data[1]);
                int doctorId = Integer.parseInt(data[2]);
                String date = data[3];
                String time = data[4];
                String status = data[5];

                Appointment appointment = new Appointment(
                        appointmentId,
                        patientId,
                        doctorId,
                        date,
                        time,
                        status
                );

                appointments.add(appointment);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Error Loading Appointments!");
        }
    }
    // ================= SAVE BILL =================
    public static void saveBill(String data) {

        try {

            FileWriter writer = new FileWriter("bills.txt", true);
            writer.write(data);
            writer.write("\n");
            writer.close();

        } catch (IOException e) {

            System.out.println("Error Saving Bill!");

        }

    }

    // ================= LOAD BILLS =================
    public static void loadBills(ArrayList<Bill> bills) {

        File file = new File("bills.txt");

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int billId = Integer.parseInt(data[0]);
                int patientId = Integer.parseInt(data[1]);
                double consultationFee = Double.parseDouble(data[2]);
                double roomCharge = Double.parseDouble(data[3]);
                double medicineCharge = Double.parseDouble(data[4]);

                Bill bill = new Bill(
                        billId,
                        patientId,
                        consultationFee,
                        roomCharge,
                        medicineCharge
                );

                bills.add(bill);

            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Error Loading Bills!");

        }

    }
}