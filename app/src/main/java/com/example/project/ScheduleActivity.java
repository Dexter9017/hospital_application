package com.example.project;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class ScheduleActivity extends AppCompatActivity {

    private RecyclerView rvEvents;
    private EventAdapter adapter;
    private List<Event> allEvents;
    private List<Event> filteredEvents;
    private CalendarView calendarView;
    private MaterialButton btnAddEvent;
    private String currentlySelectedDate = "2023-10-24";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        calendarView = findViewById(R.id.calendarView);
        rvEvents = findViewById(R.id.rvEvents);
        btnAddEvent = findViewById(R.id.btnAddEvent);

        rvEvents.setLayoutManager(new LinearLayoutManager(this));

        allEvents = new ArrayList<>();
        filteredEvents = new ArrayList<>();
        loadAllEvents();

        adapter = new EventAdapter(filteredEvents, new EventAdapter.OnEventCancelListener() {
            @Override
            public void onCancel(Event event, int position) {
                // Remove from all events
                allEvents.remove(event);
                // Remove from filtered list and update UI
                filteredEvents.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(ScheduleActivity.this, "Event Canceled", Toast.LENGTH_SHORT).show();
            }
        });
        rvEvents.setAdapter(adapter);

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                currentlySelectedDate = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
                filterEventsByDate(currentlySelectedDate);
            }
        });

        btnAddEvent.setOnClickListener(v -> {
            Toast.makeText(this, "Add event feature coming soon!", Toast.LENGTH_SHORT).show();
        });

        // Show today's events by default
        filterEventsByDate(currentlySelectedDate);
    }

    private void loadAllEvents() {
        allEvents.add(new Event("Annual Health Checkup", "10:30 AM - 11:30 AM", "2023-10-24", 0));
        allEvents.add(new Event("Lab Results Review", "02:00 PM - 02:30 PM", "2023-10-24", 1));
        allEvents.add(new Event("Dentist Appointment", "09:00 AM - 10:00 AM", "2023-10-25", 0));
        allEvents.add(new Event("Physiotherapy", "04:00 PM - 05:00 PM", "2023-10-26", 0));
    }

    private void filterEventsByDate(String date) {
        filteredEvents.clear();
        for (Event event : allEvents) {
            if (event.getDate().equals(date)) {
                filteredEvents.add(event);
            }
        }
        adapter.notifyDataSetChanged();
    }
}