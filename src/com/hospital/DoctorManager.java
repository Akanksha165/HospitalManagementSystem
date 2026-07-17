package com.hospital;

import java.util.ArrayList;

public class DoctorManager {

    private ArrayList<Doctor> doctors = new ArrayList<>();

    // Add Doctor
    public boolean addDoctor(Doctor doctor) {

        for (Doctor d : doctors) {
            if (d.getDoctorId() == doctor.getDoctorId()) {
                return false;
            }
        }

        doctors.add(doctor);
        return true;
    }

    // View Doctors
    public void viewDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("No Doctors Available.");
            return;
        }

        for (Doctor d : doctors) {
            d.displayDoctor();
        }
    }

    // Search Doctor
    public Doctor searchDoctor(int id) {

        for (Doctor d : doctors) {

            if (d.getDoctorId() == id) {
                return d;
            }
        }

        return null;
    }

    // Delete Doctor
    public boolean deleteDoctor(int id) {

        for (int i = 0; i < doctors.size(); i++) {

            if (doctors.get(i).getDoctorId() == id) {

                doctors.remove(i);
                return true;
            }
        }

        return false;
    }
}