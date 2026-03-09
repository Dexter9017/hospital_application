package com.example.project;

import java.util.ArrayList;
import java.util.List;

public class DataRepository {
    private static DataRepository instance;
    private List<Appointment> appointments;

    private DataRepository() {
        appointments = new ArrayList<>();
        // Initial data
        appointments.add(new Appointment("Dr. John Doe", "Oct 24, 2023", "10:00 AM", "Confirmed"));
        appointments.add(new Appointment("Dr. Sarah Smith", "Oct 25, 2023", "11:30 AM", "Pending"));
    }

    public static synchronized DataRepository getInstance() {
        if (instance == null) {
            instance = new DataRepository();
        }
        return instance;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public void removeAppointment(int position) {
        if (position >= 0 && position < appointments.size()) {
            appointments.remove(position);
        }
    }
}