package com.example.project;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> events;
    private OnEventCancelListener cancelListener;

    public interface OnEventCancelListener {
        void onCancel(Event event, int position);
    }

    public EventAdapter(List<Event> events, OnEventCancelListener cancelListener) {
        this.events = events;
        this.cancelListener = cancelListener;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        Event event = events.get(position);
        holder.tvTitle.setText(event.getTitle());
        holder.tvTime.setText(event.getTime());
        
        if (event.getType() == 1) {
            holder.viewIndicator.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.success));
        } else {
            holder.viewIndicator.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.accent));
        }

        holder.btnCancel.setOnClickListener(v -> {
            if (cancelListener != null) {
                cancelListener.onCancel(event, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvTime;
        View viewIndicator;
        MaterialButton btnCancel;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvEventTitle);
            tvTime = itemView.findViewById(R.id.tvEventTime);
            viewIndicator = itemView.findViewById(R.id.viewIndicator);
            btnCancel = itemView.findViewById(R.id.btnCancelEvent);
        }
    }
}