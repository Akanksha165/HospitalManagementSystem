package com.hospital;

public class Doctor {

    private int doctorId;
    private String doctorName;
    private String specialization;
    private int experience;

    public Doctor(int doctorId, String doctorName,
                  String specialization, int experience) {

        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.experience = experience;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getExperience() {
        return experience;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void displayDoctor() {

        System.out.println("----------------------------------");
        System.out.println("Doctor ID      : " + doctorId);
        System.out.println("Doctor Name    : " + doctorName);
        System.out.println("Specialization : " + specialization);
        System.out.println("Experience     : " + experience + " Years");
        System.out.println("----------------------------------");

    }
}