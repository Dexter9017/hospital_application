package com.example.project;

import java.io.Serializable;

public class Report implements Serializable {
    private String title;
    private String date;
    private String type;
    private String doctorName;
    private String status;
    private String description;
    private String resultValue;

    public Report(String title, String date, String type, String doctorName, String status, String description, String resultValue) {
        this.title = title;
        this.date = date;
        this.type = type;
        this.doctorName = doctorName;
        this.status = status;
        this.description = description;
        this.resultValue = resultValue;
    }

    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getType() { return type; }
    public String getDoctorName() { return doctorName; }
    public String getStatus() { return status; }
    public String getDescription() { return description; }
    public String getResultValue() { return resultValue; }
}