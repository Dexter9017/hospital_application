package com.example.project;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.AppointmentViewHolder> {

    private List<Appointment> appointments;
    private OnAppointmentCancelListener cancelListener;

    public interface OnAppointmentCancelListener {
        void onCancel(int position);
    }

    public AppointmentAdapter(List<Appointment> appointments, OnAppointmentCancelListener listener) {
        this.appointments = appointments;
        this.cancelListener = listener;
    }

    @NonNull
    @Override
    public AppointmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_appointment, parent, false);
        return new AppointmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentViewHolder holder, int position) {
        Appointment appointment = appointments.get(position);
        holder.tvDoctor.setText(appointment.getDoctorName());
        holder.tvDateTime.setText(appointment.getDate() + " - " + appointment.getTime());
        holder.tvStatus.setText(appointment.getStatus());

        holder.btnCancel.setOnClickListener(v -> {
            if (cancelListener != null) {
                cancelListener.onCancel(holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return appointments.size();
    }

    static class AppointmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvDoctor, tvDateTime, tvStatus;
        Button btnCancel;

        public AppointmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDoctor = itemView.findViewById(R.id.tvApptDoctor);
            tvDateTime = itemView.findViewById(R.id.tvApptDateTime);
            tvStatus = itemView.findViewById(R.id.tvApptStatus);
            btnCancel = itemView.findViewById(R.id.btnCancel);
        }
    }
}