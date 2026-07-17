package com.hospital;

public class Bed {

    private int bedNumber;
    private boolean occupied;

    public Bed(int bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
    }

    public int getBedNumber() {
        return bedNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void occupy() {
        occupied = true;
    }

    public void free() {
        occupied = false;
    }
}