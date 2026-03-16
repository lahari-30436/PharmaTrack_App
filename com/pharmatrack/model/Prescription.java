package com.pharmatrack.model;

public class Prescription {

    int prescriptionId;
    String patientName;
    public String medicineName;

    public Prescription(int prescriptionId, String patientName, String medicineName) {

        this.prescriptionId = prescriptionId;
        this.patientName = patientName;
        this.medicineName = medicineName;

    }

    public void display() {

        System.out.println("Prescription ID: " + prescriptionId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Medicine: " + medicineName);

    }
}