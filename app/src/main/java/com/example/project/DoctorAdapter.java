package com.example.project;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private List<Doctor> doctors;

    public DoctorAdapter(List<Doctor> doctors) {
        this.doctors = doctors;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        Doctor doctor = doctors.get(position);
        holder.tvName.setText(doctor.getName());
        holder.tvSpecialty.setText(doctor.getSpecialty());
        holder.tvDepartment.setText(doctor.getDepartment());
        holder.tvFees.setText(String.format(Locale.getDefault(), "rs%.2f", doctor.getFees()));
        holder.ivDoctor.setImageResource(doctor.getImageResId());
        
        holder.btnBook.setOnClickListener(v -> {
            Appointment newAppt = new Appointment(doctor.getName(), "Oct 27, 2023", "09:00 AM", "Confirmed");
            DataRepository.getInstance().addAppointment(newAppt);
            
            Toast.makeText(v.getContext(), "Booking Confirmed for " + doctor.getName() + " (Fees: $" + doctor.getFees() + ")", Toast.LENGTH_SHORT).show();
            
            Intent intent = new Intent(v.getContext(), AppointmentsActivity.class);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return doctors.size();
    }

    static class DoctorViewHolder extends RecyclerView.ViewHolder {
        ImageView ivDoctor;
        TextView tvName, tvSpecialty, tvDepartment, tvFees;
        Button btnBook;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            ivDoctor = itemView.findViewById(R.id.ivDoctor);
            tvName = itemView.findViewById(R.id.tvDoctorName);
            tvSpecialty = itemView.findViewById(R.id.tvSpecialty);
            tvDepartment = itemView.findViewById(R.id.tvDepartment);
            tvFees = itemView.findViewById(R.id.tvFees);
            btnBook = itemView.findViewById(R.id.btnBook);
        }
    }
}