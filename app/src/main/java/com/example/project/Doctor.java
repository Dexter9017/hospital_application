package com.example.project;

public class Doctor {
    private String name;
    private String specialty;
    private int imageResId;
    private String department;
    private double fees;

    public Doctor(String name, String specialty, int imageResId, String department, double fees) {
        this.name = name;
        this.specialty = specialty;
        this.imageResId = imageResId;
        this.department = department;
        this.fees = fees;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getDepartment() {
        return department;
    }

    public double getFees() {
        return fees;
    }
}