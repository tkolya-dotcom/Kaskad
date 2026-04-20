package com.cascade.dancestudio.ui.calendar;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;
import com.cascade.dancestudio.utils.PreferencesManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class EventDetailsDialog extends DialogFragment {

    private static final String ARG_EVENT = "event";
    private CalendarEvent event;

    public static EventDetailsDialog newInstance(CalendarEvent event) {
        EventDetailsDialog dialog = new EventDetailsDialog();
        Bundle args = new Bundle();
        args.putParcelable(ARG_EVENT, event);
        dialog.setArguments(args);
        return dialog;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            event = getArguments().getParcelable(ARG_EVENT);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_event_details, container, false);

        TextView tvEventTitle = view.findViewById(R.id.tvEventTitle);
        TextView tvEventType = view.findViewById(R.id.tvEventType);
        TextView tvEventDate = view.findViewById(R.id.tvEventDate);
        TextView tvEventTime = view.findViewById(R.id.tvEventTime);
        TextView tvEventLocation = view.findViewById(R.id.tvEventLocation);
        TextView tvEventDescription = view.findViewById(R.id.tvEventDescription);
        TextView tvTeacherName = view.findViewById(R.id.tvTeacherName);
        TextView tvAttendance = view.findViewById(R.id.tvAttendance);
        Button btnClose = view.findViewById(R.id.btnClose);

        // Role-based action buttons
        LinearLayout layoutAdminActions = view.findViewById(R.id.layoutAdminActions);
        LinearLayout layoutTeacherActions = view.findViewById(R.id.layoutTeacherActions);
        LinearLayout layoutStudentActions = view.findViewById(R.id.layoutStudentActions);

        Button btnEditEvent = view.findViewById(R.id.btnEditEvent);
        Button btnDeleteEvent = view.findViewById(R.id.btnDeleteEvent);
        Button btnMarkAttendance = view.findViewById(R.id.btnMarkAttendance);
        Button btnJoinEvent = view.findViewById(R.id.btnJoinEvent);
        Button btnLeaveEvent = view.findViewById(R.id.btnLeaveEvent);

        if (event != null) {
            tvEventTitle.setText(event.getTitle() != null ? event.getTitle() : "No Title");
            tvEventType.setText(event.getType() != null ? event.getType() : "Event");
            tvEventLocation.setText(event.getLocation() != null ? event.getLocation() : "TBD");
            tvEventDescription.setText(event.getDescription() != null ? event.getDescription() : "No description");
            tvTeacherName.setText(event.getTeacherName() != null ? event.getTeacherName() : "TBD");

            // Format date and time
            SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault());
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());

            tvEventDate.setText(dateFormat.format(new Date(event.getStartTime())));
            tvEventTime.setText(timeFormat.format(new Date(event.getStartTime())) + " - " +
                               timeFormat.format(new Date(event.getEndTime())));

            // Attendance info
            String attendance = event.getCurrentParticipants() + " / " + event.getMaxParticipants();
            tvAttendance.setText(attendance);
        }

        // Show appropriate actions based on user role
        setupRoleBasedActions(layoutAdminActions, layoutTeacherActions, layoutStudentActions);

        btnClose.setOnClickListener(v -> dismiss());

        // Action button click listeners
        btnEditEvent.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Edit event functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        btnDeleteEvent.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Delete event functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        btnMarkAttendance.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Mark attendance functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        btnJoinEvent.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Join event functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        btnLeaveEvent.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Leave event functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    private void setupRoleBasedActions(LinearLayout adminLayout, LinearLayout teacherLayout, LinearLayout studentLayout) {
        PreferencesManager preferencesManager = new PreferencesManager(getContext());
        String userRole = preferencesManager.getUserRole();

        if (userRole == null) {
            // Default to student actions if no role
            studentLayout.setVisibility(View.VISIBLE);
            return;
        }

        switch (userRole.toLowerCase()) {
            case "admin":
            case "super_admin":
                adminLayout.setVisibility(View.VISIBLE);
                break;
            case "teacher":
                teacherLayout.setVisibility(View.VISIBLE);
                break;
            case "child":
            case "parent":
            default:
                studentLayout.setVisibility(View.VISIBLE);
                break;
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
}
