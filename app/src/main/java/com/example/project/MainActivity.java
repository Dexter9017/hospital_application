package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvDoctors;
    private DoctorAdapter adapter;
    private List<Doctor> doctorList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvDoctors = findViewById(R.id.rvDoctors);
        rvDoctors.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        doctorList = new ArrayList<>();
        loadDoctors();

        adapter = new DoctorAdapter(doctorList);
        rvDoctors.setAdapter(adapter);

        setupDashboardCards();
    }

    private void setupDashboardCards() {
        View cardAppointments = findViewById(R.id.cardAppointments);
        View cardReports = findViewById(R.id.cardReports);
        View cardSchedule = findViewById(R.id.cardSchedule);
        View cardStatistics = findViewById(R.id.cardStatistics);

        cardAppointments.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AppointmentsActivity.class)));
        cardReports.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ReportsActivity.class)));
        cardSchedule.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ScheduleActivity.class)));
        cardStatistics.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, StatisticsActivity.class)));
    }

    private void loadDoctors() {
        doctorList.add(new Doctor("Dr. Eva", "Cardiologist", android.R.drawable.ic_menu_my_calendar, "Cardiology", 1500));
        doctorList.add(new Doctor("Dr. Hari", "Pediatrician", android.R.drawable.ic_menu_my_calendar, "Pediatrics", 1000));
        doctorList.add(new Doctor("Dr. narendra Modi", "Neurologist", android.R.drawable.ic_menu_my_calendar, "Neurology", 2000));
        doctorList.add(new Doctor("Dr. Doland trump", "Dermatologist", android.R.drawable.ic_menu_my_calendar, "Dermatology", 1200));
    }
}