package com.cascade.dancestudio.ui.calendar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cascade.dancestudio.databinding.FragmentCalendarBinding;
import com.cascade.dancestudio.ui.adapters.ClassesAdapter;
import com.cascade.dancestudio.ui.viewmodel.CalendarViewModel;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;
import com.cascade.dancestudio.data.remote.dto.ClassItem;
import com.cascade.dancestudio.data.remote.dto.DanceClass;
import com.applandeo.materialcalendarview.CalendarDay;
import com.applandeo.materialcalendarview.EventDay;
import com.applandeo.materialcalendarview.listeners.OnCalendarDayClickListener;
import com.applandeo.materialcalendarview.exceptions.OutOfDateRangeException;
import dagger.hilt.android.AndroidEntryPoint;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;


@AndroidEntryPoint
public class CalendarFragment extends Fragment {

    private FragmentCalendarBinding binding;
    private CalendarViewModel viewModel;
    private ClassesAdapter classesAdapter;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCalendarBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        viewModel = new ViewModelProvider(requireActivity()).get(CalendarViewModel.class);

        setupCalendar();
        setupRecyclerViews();
        observeViewModel();
        setupClickListeners();
    }

    private void setupCalendar() {

        // Set current date using setDate method
        Calendar calendar = Calendar.getInstance();
        try {
            binding.calendarView.setDate(calendar);
        } catch (OutOfDateRangeException e) {
            // Handle out of range date by setting to minimum date
            Calendar minCalendar = Calendar.getInstance();
            minCalendar.add(Calendar.MONTH, -3);
            try {
                binding.calendarView.setDate(minCalendar);
            } catch (OutOfDateRangeException ex) {
                // If minimum date also fails, just log the error
            }
            viewModel.selectDate(dateFormat.format(minCalendar.getTime()));
        }

        binding.calendarView.setOnCalendarDayClickListener(new OnCalendarDayClickListener() {
            @Override
            public void onClick(@NonNull CalendarDay calendarDay) {
                try {
                    String selectedDate = dateFormat.format(calendarDay.getCalendar().getTime());
                    viewModel.selectDate(selectedDate);
                } catch (Exception e) {
                    // Handle date formatting error
                    android.widget.Toast.makeText(getContext(), "Error selecting date", android.widget.Toast.LENGTH_SHORT).show();
                }
            }
        });


        Calendar minCalendar = Calendar.getInstance();
        minCalendar.add(Calendar.MONTH, -3);
        binding.calendarView.setMinimumDate(minCalendar);

        Calendar maxCalendar = Calendar.getInstance();
        maxCalendar.add(Calendar.MONTH, 6);
        binding.calendarView.setMaximumDate(maxCalendar);
    }

    private void setupRecyclerViews() {
        classesAdapter = new ClassesAdapter(classItem -> {

            viewModel.openClassDetails(classItem.getId());
        });
        binding.recyclerViewClasses.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewClasses.setAdapter(classesAdapter);
    }

    private void observeViewModel() {

        viewModel.selectedDate.observe(getViewLifecycleOwner(), date -> {
            if (date != null) {
                binding.tvSelectedDate.setText(formatDateForDisplay(date));
            }
        });


        viewModel.classesForDate.observe(getViewLifecycleOwner(), classes -> {
            if (classes != null) {
                // Convert List<DanceClass> to List<ClassItem>
                List<ClassItem> classItems = new ArrayList<>();
                for (DanceClass danceClass : classes) {
                    ClassItem classItem = new ClassItem(
                        danceClass.getId(),
                        danceClass.getName(),
                        danceClass.getTime(),
                        danceClass.getStudentCount(),
                        danceClass.getInstructorName(),
                        danceClass.getRoom()
                    );
                    classItems.add(classItem);
                }
                classesAdapter.setClasses(classItems);
                binding.tvClassesCount.setText(classItems.size() + " Classes");

                if (classItems.isEmpty()) {
                    binding.tvNoClasses.setVisibility(View.VISIBLE);
                    binding.recyclerViewClasses.setVisibility(View.GONE);
                } else {
                    binding.tvNoClasses.setVisibility(View.GONE);
                    binding.recyclerViewClasses.setVisibility(View.VISIBLE);
                }
            }
        });


        viewModel.calendarEvents.observe(getViewLifecycleOwner(), events -> {
            if (events != null) {
                updateCalendarWithEvents(events);
            }
        });


        viewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            }
        });


        viewModel.upcomingEvents.observe(getViewLifecycleOwner(), events -> {
            if (events != null) {
                binding.tvUpcomingEvents.setText(events.size() + " Upcoming Events");
            }
        });

        viewModel.currentViewType.observe(getViewLifecycleOwner(), viewType -> {
            if (viewType != null) {
                updateCalendarView(viewType);
            }
        });
    }

    private void setupClickListeners() {
        binding.btnToday.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            try {
                binding.calendarView.setDate(calendar);
                viewModel.selectDate(dateFormat.format(new Date()));
            } catch (OutOfDateRangeException e) {
                // Handle out of range date by setting to minimum date
                Calendar minCalendar = Calendar.getInstance();
                minCalendar.add(Calendar.MONTH, -3);
                try {
                    binding.calendarView.setDate(minCalendar);
                    viewModel.selectDate(dateFormat.format(minCalendar.getTime()));
                    android.widget.Toast.makeText(getContext(), "Date out of range, showing earliest date", android.widget.Toast.LENGTH_SHORT).show();
                } catch (OutOfDateRangeException ex) {
                    // If minimum date also fails, just log or ignore
                }
            }
        });

        binding.btnPreviousMonth.setOnClickListener(v -> {
            Calendar currentCalendar = binding.calendarView.getCurrentPageDate();
            currentCalendar.add(Calendar.MONTH, -1);
            try {
                binding.calendarView.setDate(currentCalendar);
                viewModel.selectDate(dateFormat.format(currentCalendar.getTime()));
            } catch (OutOfDateRangeException e) {
                android.widget.Toast.makeText(getContext(), "Cannot go further back", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnNextMonth.setOnClickListener(v -> {
            Calendar currentCalendar = binding.calendarView.getCurrentPageDate();
            currentCalendar.add(Calendar.MONTH, 1);
            try {
                binding.calendarView.setDate(currentCalendar);
                viewModel.selectDate(dateFormat.format(currentCalendar.getTime()));
            } catch (OutOfDateRangeException e) {
                android.widget.Toast.makeText(getContext(), "Cannot go further forward", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnAddClass.setOnClickListener(v -> {

            viewModel.addNewClass();
        });

        binding.btnViewWeek.setOnClickListener(v -> {

            viewModel.switchToWeekView();
        });

        binding.btnViewMonth.setOnClickListener(v -> {

            viewModel.switchToMonthView();
        });
    }

    private String formatDateForDisplay(String date) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault());
            Date parsedDate = inputFormat.parse(date);
            return parsedDate != null ? outputFormat.format(parsedDate) : date;
        } catch (Exception e) {
            return date;
        }
    }

    private void showEventDetailsDialog(CalendarEvent event) {
        EventDetailsDialog dialog = EventDetailsDialog.newInstance(event);
        dialog.show(getChildFragmentManager(), "EventDetailsDialog");
    }

    private void updateCalendarWithEvents(List<CalendarEvent> events) {
        List<EventDay> eventDays = new ArrayList<>();

        // Group events by date
        Map<String, List<CalendarEvent>> eventsByDate = new HashMap<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        for (CalendarEvent event : events) {
            String dateKey = dateFormat.format(new Date(event.getStartTime()));
            if (!eventsByDate.containsKey(dateKey)) {
                eventsByDate.put(dateKey, new ArrayList<>());
            }
            eventsByDate.get(dateKey).add(event);
        }

        // Create EventDay objects for dates with events
        for (Map.Entry<String, List<CalendarEvent>> entry : eventsByDate.entrySet()) {
            try {
                Date date = dateFormat.parse(entry.getKey());
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);

                // Create event dots (limited to 3 colors for simplicity)
                List<CalendarEvent> dayEvents = entry.getValue();

                for (int i = 0; i < Math.min(dayEvents.size(), 3); i++) {
                    CalendarEvent event = dayEvents.get(i);
                    int color = getEventColor(event.getType());
                    eventDays.add(new EventDay(calendar, color));
                }

            } catch (Exception e) {
                // Skip invalid dates
            }
        }

        // Set events on calendar view - EventDay list is correct
        binding.calendarView.setEvents(eventDays);
    }

    private int getEventColor(String eventType) {
        if (eventType == null) return ContextCompat.getColor(requireContext(), com.cascade.dancestudio.R.color.colorPrimary);

        switch (eventType.toLowerCase()) {
            case "занятие":
                return ContextCompat.getColor(requireContext(), com.cascade.dancestudio.R.color.colorPrimary);
            case "мероприятие":
                return ContextCompat.getColor(requireContext(), com.cascade.dancestudio.R.color.colorAccent);
            case "выступление":
                return ContextCompat.getColor(requireContext(), com.cascade.dancestudio.R.color.colorSecondary);
            case "обучение":
                return ContextCompat.getColor(requireContext(), com.cascade.dancestudio.R.color.primary_variant);
            default:
                return ContextCompat.getColor(requireContext(), com.cascade.dancestudio.R.color.colorPrimary);
        }
    }

    private void updateCalendarView(CalendarViewModel.CalendarViewType viewType) {
        // Update UI based on view type
        String message = "Switched to " + viewType.name().toLowerCase() + " view";

        // For now, show toast and potentially adjust calendar display
        // TODO: Implement actual view switching (Week/Day views would require custom implementation)
        android.widget.Toast.makeText(getContext(), message, android.widget.Toast.LENGTH_SHORT).show();

        // Could hide/show different UI elements based on view type
        switch (viewType) {
            case MONTH:
                // Month view - show full calendar
                binding.calendarView.setVisibility(View.VISIBLE);
                break;
            case WEEK:
                // Week view - could show a different layout or filter
                binding.calendarView.setVisibility(View.VISIBLE);
                break;
            case DAY:
                // Day view - could focus on selected day details
                binding.calendarView.setVisibility(View.VISIBLE);
                break;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
