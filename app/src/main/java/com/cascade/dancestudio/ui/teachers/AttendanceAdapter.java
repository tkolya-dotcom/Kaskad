package com.cascade.dancestudio.ui.teachers;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.model.StudentAttendance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder> {

    public enum SortType {
        NONE,
        NAME_ASC,
        NAME_DESC,
        GROUP_ASC,
        GROUP_DESC,
        ATTENDANCE_ASC,
        ATTENDANCE_DESC
    }

    private List<StudentAttendance> attendanceList = new ArrayList<>();
    private List<StudentAttendance> originalList = new ArrayList<>();
    private SortType currentSortType = SortType.NONE;

    @NonNull
    @Override
    public AttendanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_attendance, parent, false);
        return new AttendanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttendanceViewHolder holder, int position) {
        StudentAttendance attendance = attendanceList.get(position);
        holder.bind(attendance);
    }

    @Override
    public int getItemCount() {
        return attendanceList.size();
    }

    public void setAttendanceList(List<StudentAttendance> attendanceList) {
        this.originalList = new ArrayList<>(attendanceList != null ? attendanceList : new ArrayList<>());
        this.attendanceList = new ArrayList<>(this.originalList);
        applyCurrentSort();
        notifyDataSetChanged();
    }

    public void sortByName() {
        if (currentSortType == SortType.NAME_ASC) {
            currentSortType = SortType.NAME_DESC;
        } else {
            currentSortType = SortType.NAME_ASC;
        }
        applyCurrentSort();
    }

    public void sortByGroup() {
        if (currentSortType == SortType.GROUP_ASC) {
            currentSortType = SortType.GROUP_DESC;
        } else {
            currentSortType = SortType.GROUP_ASC;
        }
        applyCurrentSort();
    }

    public void sortByAttendance() {
        if (currentSortType == SortType.ATTENDANCE_ASC) {
            currentSortType = SortType.ATTENDANCE_DESC;
        } else {
            currentSortType = SortType.ATTENDANCE_ASC;
        }
        applyCurrentSort();
    }

    private void applyCurrentSort() {
        if (attendanceList == null || attendanceList.isEmpty()) return;

        switch (currentSortType) {
            case NAME_ASC:
                Collections.sort(attendanceList, Comparator.comparing(StudentAttendance::getStudentName));
                break;
            case NAME_DESC:
                Collections.sort(attendanceList, Comparator.comparing(StudentAttendance::getStudentName).reversed());
                break;
            case GROUP_ASC:
                Collections.sort(attendanceList, Comparator.comparing(StudentAttendance::getGroupName));
                break;
            case GROUP_DESC:
                Collections.sort(attendanceList, Comparator.comparing(StudentAttendance::getGroupName).reversed());
                break;
            case ATTENDANCE_ASC:
                Collections.sort(attendanceList, Comparator.comparingDouble(StudentAttendance::getAttendancePercent));
                break;
            case ATTENDANCE_DESC:
                Collections.sort(attendanceList, Comparator.comparingDouble(StudentAttendance::getAttendancePercent).reversed());
                break;
            case NONE:
            default:
                attendanceList = new ArrayList<>(originalList);
                break;
        }
        notifyDataSetChanged();
    }

    public void filterByName(String query) {
        if (query == null || query.trim().isEmpty()) {
            attendanceList = new ArrayList<>(originalList);
        } else {
            attendanceList = new ArrayList<>();
            String lowerQuery = query.toLowerCase();
            for (StudentAttendance attendance : originalList) {
                if (attendance.getStudentName().toLowerCase().contains(lowerQuery)) {
                    attendanceList.add(attendance);
                }
            }
        }
        applyCurrentSort();
    }

    public SortType getCurrentSortType() {
        return currentSortType;
    }

    static class AttendanceViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvStudentName;
        private final TextView tvGroup;
        private final TextView tvTotalLessons;
        private final TextView tvPresent;
        private final TextView tvLate;
        private final TextView tvAbsent;
        private final TextView tvAttendancePercent;

        public AttendanceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStudentName = itemView.findViewById(R.id.tv_student_name);
            tvGroup = itemView.findViewById(R.id.tv_group);
            tvTotalLessons = itemView.findViewById(R.id.tv_total_lessons);
            tvPresent = itemView.findViewById(R.id.tv_present);
            tvLate = itemView.findViewById(R.id.tv_late);
            tvAbsent = itemView.findViewById(R.id.tv_absent);
            tvAttendancePercent = itemView.findViewById(R.id.tv_attendance_percent);
        }

        public void bind(StudentAttendance attendance) {
            tvStudentName.setText(attendance.getStudentName());
            tvGroup.setText(attendance.getGroupName());
            tvTotalLessons.setText(String.valueOf(attendance.getTotalLessons()));
            tvPresent.setText(String.valueOf(attendance.getPresentCount()));
            tvLate.setText(String.valueOf(attendance.getLateCount()));
            tvAbsent.setText(String.valueOf(attendance.getAbsentCount()));
            tvAttendancePercent.setText(String.format("%.1f%%", attendance.getAttendancePercent()));
        }
    }
}
