package com.hospital;

import java.util.ArrayList;

public class PatientManager {

    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Bed> beds = new ArrayList<>();

    public PatientManager() {

        // Create 10 beds
        for (int i = 1; i <= 10; i++) {
            beds.add(new Bed(i));
        }
    }

    // Add Patient
    public boolean addPatient(Patient patient) {

        // Check duplicate ID
        for (Patient p : patients) {
            if (p.getPatientId() == patient.getPatientId()) {
                return false;
            }
        }

        int bedNo = assignBed();

        if (bedNo == -1) {
            System.out.println("No Beds Available!");
            return false;
        }

        patient.setBedNumber(bedNo);

        patients.add(patient);

        return true;
    }

    // View Patients
    public void viewPatients() {

        if (patients.isEmpty()) {
            System.out.println("No Patients Found.");
            return;
        }

        for (Patient p : patients) {
            p.displayPatient();
        }
    }

    // Search Patient
    public Patient updtaePatient(int id) {

        for (Patient p : patients) {

            if (p.getPatientId() == id) {
                return p;
            }
        }

        return null;
    }

    // Delete Patient
    public boolean deletePatient(int id) {

        for (int i = 0; i < patients.size(); i++) {

            if (patients.get(i).getPatientId() == id) {

                releaseBed(patients.get(i).getBedNumber());

                patients.remove(i);

                return true;
            }
        }

        return false;
    }

    // Show Bed Status
    public void showBeds() {

        System.out.println("\n====== BED STATUS ======");

        for (Bed b : beds) {

            if (b.isOccupied()) {

                System.out.println("Bed " + b.getBedNumber() + " : OCCUPIED");

            } else {

                System.out.println("Bed " + b.getBedNumber() + " : FREE");

            }
        }
    }

    // Assign Bed
    private int assignBed() {

        for (Bed b : beds) {

            if (!b.isOccupied()) {

                b.occupy();

                return b.getBedNumber();
            }
        }

        return -1;
    }

    // Release Bed
    private void releaseBed(int bedNo) {

        for (Bed b : beds) {

            if (b.getBedNumber() == bedNo) {

                b.free();

                return;
            }
        }
    }
}