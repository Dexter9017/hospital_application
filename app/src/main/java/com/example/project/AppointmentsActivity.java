package com.example.project;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentsActivity extends AppCompatActivity {

    private RecyclerView rvAppointments;
    private AppointmentAdapter adapter;
    private List<Appointment> appointmentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointments);

        rvAppointments = findViewById(R.id.rvAppointments);
        rvAppointments.setLayoutManager(new LinearLayoutManager(this));

        // Use the shared data repository
        appointmentList = DataRepository.getInstance().getAppointments();

        adapter = new AppointmentAdapter(appointmentList, new AppointmentAdapter.OnAppointmentCancelListener() {
            @Override
            public void onCancel(int position) {
                // Remove from repository
                DataRepository.getInstance().removeAppointment(position);
                // Update UI
                adapter.notifyItemRemoved(position);
                Toast.makeText(AppointmentsActivity.this, "Appointment Canceled", Toast.LENGTH_SHORT).show();
            }
        });
        rvAppointments.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the list when returning to this activity
        adapter.notifyDataSetChanged();
    }
}