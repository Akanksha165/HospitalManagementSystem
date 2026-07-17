package com.hospital;

public class Bill {

    private int billId;
    private int patientId;
    private double consultationFee;
    private double roomCharge;
    private double medicineCharge;
    private double totalAmount;

    // Constructor
    public Bill(int billId, int patientId,
                double consultationFee,
                double roomCharge,
                double medicineCharge) {

        this.billId = billId;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.roomCharge = roomCharge;
        this.medicineCharge = medicineCharge;

        this.totalAmount = consultationFee + roomCharge + medicineCharge;
    }

    // Getters
    public int getBillId() {
        return billId;
    }

    public int getPatientId() {
        return patientId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getRoomCharge() {
        return roomCharge;
    }

    public double getMedicineCharge() {
        return medicineCharge;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Display Bill
    public void displayBill() {

        System.out.println("-------------------------------------");
        System.out.println("Bill ID          : " + billId);
        System.out.println("Patient ID       : " + patientId);
        System.out.println("Consultation Fee : ₹" + consultationFee);
        System.out.println("Room Charge      : ₹" + roomCharge);
        System.out.println("Medicine Charge  : ₹" + medicineCharge);
        System.out.println("-------------------------------------");
        System.out.println("Total Amount     : ₹" + totalAmount);
        System.out.println("-------------------------------------");

    }
}