package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.model.AttendanceSummary;
import com.cascade.dancestudio.data.model.StudentAttendance;
import com.cascade.dancestudio.data.repository.AttendanceRepository;
import com.cascade.dancestudio.utils.PreferencesManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.inject.Inject;

public class AttendanceViewModel extends ViewModel {

    private final AttendanceRepository repository;
    private final PreferencesManager preferencesManager;

    private final MutableLiveData<AttendanceSummary> attendanceSummary = new MutableLiveData<>();
    private final MutableLiveData<List<StudentAttendance>> studentAttendanceList = new MutableLiveData<>();
    private final MutableLiveData<List<StudentAttendance>> filteredAttendanceList = new MutableLiveData<>();
    private final MutableLiveData<String> selectedGroupId = new MutableLiveData<>();
    private final MutableLiveData<String> selectedDate = new MutableLiveData<>();
    private final MutableLiveData<String> currentRole = new MutableLiveData<>();
    private final MutableLiveData<String> currentStudentId = new MutableLiveData<>();
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>();
    private final MutableLiveData<String> sortBy = new MutableLiveData<>();
    private final MutableLiveData<Boolean> sortAscending = new MutableLiveData<>();

    @Inject
    public AttendanceViewModel(AttendanceRepository repository, PreferencesManager preferencesManager) {
        this.repository = repository;
        this.preferencesManager = preferencesManager;

        // Initialize with current date and default values
        selectedDate.setValue(java.text.DateFormat.getDateInstance().format(new java.util.Date()));
        selectedGroupId.setValue("all"); // Default to all groups
        currentRole.setValue(getUserRole());
        currentStudentId.setValue(getCurrentStudentId());
        searchQuery.setValue("");
        sortBy.setValue("name");
        sortAscending.setValue(true);

        // Observe repository data
        repository.getAttendanceSummary().observeForever(attendanceSummary::setValue);
        repository.getStudentAttendanceList().observeForever(this::updateFilteredList);
        repository.getIsLoading().observeForever(isLoading -> {
            // Handle loading state
        });
        repository.getErrorMessage().observeForever(errorMessage -> {
            // Handle error messages
        });

        // Observe search and sort changes
        searchQuery.observeForever(query -> updateFilteredList(studentAttendanceList.getValue()));
        sortBy.observeForever(sort -> updateFilteredList(studentAttendanceList.getValue()));
        sortAscending.observeForever(ascending -> updateFilteredList(studentAttendanceList.getValue()));
    }

    public LiveData<AttendanceSummary> getAttendanceSummary() {
        return attendanceSummary;
    }

    public LiveData<List<StudentAttendance>> getFilteredAttendanceList() {
        return filteredAttendanceList;
    }

    public LiveData<String> getSelectedGroupId() {
        return selectedGroupId;
    }

    public LiveData<String> getSelectedDate() {
        return selectedDate;
    }

    public LiveData<String> getSearchQuery() {
        return searchQuery;
    }

    public LiveData<String> getSortBy() {
        return sortBy;
    }

    public LiveData<Boolean> getSortAscending() {
        return sortAscending;
    }

    public void setSelectedGroupId(String groupId) {
        selectedGroupId.setValue(groupId);
        loadData();
    }

    public void setSelectedDate(String date) {
        selectedDate.setValue(date);
        loadData();
    }

    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
    }

    public void setSortBy(String sortBy, boolean ascending) {
        this.sortBy.setValue(sortBy);
        this.sortAscending.setValue(ascending);
    }

    public void loadData() {
        String date = selectedDate.getValue();
        String groupId = selectedGroupId.getValue();
        String role = currentRole.getValue();
        String studentId = currentStudentId.getValue();

        // For now, load mock data for UI testing
        loadMockData();

        // TODO: Uncomment when API is ready
        // repository.loadAttendanceSummary(date, groupId, role, studentId);
        // repository.loadStudentAttendanceList(date, groupId, role, studentId);
    }

    public void exportAttendanceData(String format) {
        String date = selectedDate.getValue();
        String groupId = selectedGroupId.getValue();
        String role = currentRole.getValue();
        String studentId = currentStudentId.getValue();

        repository.exportAttendance(date, groupId, format, role, studentId);
    }

    private void updateFilteredList(List<StudentAttendance> originalList) {
        if (originalList == null) {
            filteredAttendanceList.setValue(new ArrayList<>());
            return;
        }

        List<StudentAttendance> filtered = new ArrayList<>(originalList);

        // Apply search filter
        String query = searchQuery.getValue();
        if (query != null && !query.trim().isEmpty()) {
            String lowerQuery = query.toLowerCase();
            filtered = filtered.stream()
                .filter(attendance -> attendance.getStudentName().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
        }

        // Apply sorting
        String sortField = sortBy.getValue();
        Boolean ascending = sortAscending.getValue();
        if (sortField != null && ascending != null) {
            Comparator<StudentAttendance> comparator = getComparator(sortField);
            if (!ascending) {
                comparator = comparator.reversed();
            }
            Collections.sort(filtered, comparator);
        }

        filteredAttendanceList.setValue(filtered);
    }

    private Comparator<StudentAttendance> getComparator(String sortField) {
        switch (sortField) {
            case "group":
                return Comparator.comparing(StudentAttendance::getGroupName);
            case "attendance":
                return Comparator.comparingDouble(StudentAttendance::getAttendancePercent);
            case "name":
            default:
                return Comparator.comparing(StudentAttendance::getStudentName);
        }
    }

    private String getUserRole() {
        // Get user role from preferences or authentication
        return preferencesManager.getUserRole(); // Assuming this method exists
    }

    private String getCurrentStudentId() {
        // For parent role, return their child's ID
        if ("parent".equals(currentRole.getValue())) {
            return preferencesManager.getChildStudentId(); // Assuming this method exists
        }
        return null; // For admin/teacher, no specific student filter
    }

    // Mock data loading for testing UI
    private void loadMockData() {
        // Create mock attendance summary
        AttendanceSummary summary = new AttendanceSummary();
        summary.setTotalStudents(8);
        summary.setAverageAttendancePercent(78.5);
        summary.setPresentToday(6);
        summary.setLateToday(1);
        summary.setAbsentToday(1);
        attendanceSummary.setValue(summary);

        // Create mock student attendance list
        List<StudentAttendance> students = new ArrayList<>();
        students.add(createMockStudent("Иванов Иван", "Группа A", 15, 12, 1, 2));
        students.add(createMockStudent("Петрова Анна", "Группа A", 15, 11, 2, 2));
        students.add(createMockStudent("Сидоров Алексей", "Группа B", 15, 14, 0, 1));
        students.add(createMockStudent("Кузнецова Мария", "Группа B", 15, 10, 3, 2));
        students.add(createMockStudent("Васильев Дмитрий", "Группа C", 15, 13, 1, 1));
        students.add(createMockStudent("Михайлова Ольга", "Группа C", 15, 9, 4, 2));
        students.add(createMockStudent("Федоров Сергей", "Группа A", 15, 15, 0, 0));
        students.add(createMockStudent("Новикова Елена", "Группа B", 15, 8, 5, 2));

        studentAttendanceList.setValue(students);
    }

    private StudentAttendance createMockStudent(String name, String group, int totalLessons, int present, int late, int absent) {
        StudentAttendance student = new StudentAttendance();
        student.setStudentName(name);
        student.setGroupName(group);
        student.setTotalLessons(totalLessons);
        student.setPresentCount(present);
        student.setLateCount(late);
        student.setAbsentCount(absent);
        // Attendance percentage is calculated automatically in the setter
        student.setPresentCount(present);
        student.setTotalLessons(totalLessons);
        return student;
    }

    // Legacy methods for backward compatibility
    private final MutableLiveData<List<com.cascade.dancestudio.data.model.Attendance>> attendanceList = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public LiveData<List<com.cascade.dancestudio.data.model.Attendance>> getAttendanceList() {
        return attendanceList;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadAttendanceData() {
        loadData();
    }

    public void markAttendance(String studentId, boolean present) {
        // TODO: Implement attendance marking logic
    }

    public void loadAttendanceForClass(String classId) {
        setSelectedGroupId(classId);
    }

    // Methods expected by AttendanceFragment
    public void setSelectedGroup(String group) {
        setSelectedGroupId(group);
    }

    public LiveData<List<StudentAttendance>> getStudentAttendanceList() {
        return getFilteredAttendanceList();
    }
}
