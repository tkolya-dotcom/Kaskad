package com.cascade.dancestudio.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class UpcomingEventsAdapter extends ListAdapter<CalendarEvent, UpcomingEventsAdapter.EventViewHolder> {

    private final OnEventClickListener listener;

    public interface OnEventClickListener {
        void onEventClick(CalendarEvent event);
    }

    public UpcomingEventsAdapter(OnEventClickListener listener) {
        super(new DiffUtil.ItemCallback<CalendarEvent>() {
            @Override
            public boolean areItemsTheSame(@NonNull CalendarEvent oldItem, @NonNull CalendarEvent newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull CalendarEvent oldItem, @NonNull CalendarEvent newItem) {
                return oldItem.equals(newItem);
            }
        });
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_upcoming_event, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        CalendarEvent event = getItem(position);
        holder.bind(event, listener);
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvGroupName;
        private final TextView tvEventType;
        private final TextView tvDateTime;
        private final TextView tvLocation;
        private final TextView tvAttendance;
        private final TextView tvTeacher;

        EventViewHolder(View itemView) {
            super(itemView);
            tvGroupName = itemView.findViewById(R.id.tvGroupName);
            tvEventType = itemView.findViewById(R.id.tvEventType);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvAttendance = itemView.findViewById(R.id.tvAttendance);
            tvTeacher = itemView.findViewById(R.id.tvTeacher);
        }

        void bind(CalendarEvent event, OnEventClickListener listener) {
            tvGroupName.setText(event.getGroupName() != null ? event.getGroupName() : "Unknown Group");
            tvEventType.setText(event.getType() != null ? event.getType() : "Event");

            // Format date and time
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());
            String dateTime = dateFormat.format(new Date(event.getStartTime()));
            tvDateTime.setText(dateTime);

            tvLocation.setText(event.getLocation() != null ? event.getLocation() : "TBD");

            // Format attendance
            String attendance = event.getCurrentParticipants() + " / " + event.getMaxParticipants();
            tvAttendance.setText(attendance);

            tvTeacher.setText(event.getTeacherName() != null ? event.getTeacherName() : "TBD");

            itemView.setOnClickListener(v -> listener.onEventClick(event));
        }
    }
}
