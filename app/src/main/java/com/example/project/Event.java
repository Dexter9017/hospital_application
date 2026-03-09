package com.example.project;

public class Event {
    private String title;
    private String time;
    private String date; // Format: YYYY-MM-DD
    private int type; // 0 for blue/accent, 1 for green/success

    public Event(String title, String time, String date, int type) {
        this.title = title;
        this.time = time;
        this.date = date;
        this.type = type;
    }

    public String getTitle() { return title; }
    public String getTime() { return time; }
    public String getDate() { return date; }
    public int getType() { return type; }
}