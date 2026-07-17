package com.hospital;

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String phoneNumber;
    private String disease;
    private int bedNumber;

    public Patient(int patientId, String name, int age, String gender,
                   String phoneNumber, String disease, int bedNumber) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.disease = disease;
        this.bedNumber = bedNumber;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getDisease() {
        return disease;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getBedNumber() {
        return bedNumber;
    }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setDisease(String disease) { this.disease = disease; }
    public void setBedNumber(int bedNumber) { this.bedNumber = bedNumber; }

    public void displayPatient() {
        System.out.println("----------------------------------");
        System.out.println("ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Disease: " + disease);
        System.out.println("Bed: " + bedNumber);
        System.out.println("----------------------------------");
    }
}