package com.cascade.dancestudio.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.cascade.dancestudio.data.model.AttendanceSummary;
import com.cascade.dancestudio.data.model.StudentAttendance;
import com.cascade.dancestudio.data.remote.AttendanceApi;
import com.cascade.dancestudio.utils.PreferencesManager;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class AttendanceRepository {

    private final AttendanceApi attendanceApi;
    private final PreferencesManager preferencesManager;
    private final MutableLiveData<AttendanceSummary> attendanceSummary = new MutableLiveData<>();
    private final MutableLiveData<List<StudentAttendance>> studentAttendanceList = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    @Inject
    public AttendanceRepository(AttendanceApi attendanceApi, PreferencesManager preferencesManager) {
        this.attendanceApi = attendanceApi;
        this.preferencesManager = preferencesManager;
    }

    public LiveData<AttendanceSummary> getAttendanceSummary() {
        return attendanceSummary;
    }

    public LiveData<List<StudentAttendance>> getStudentAttendanceList() {
        return studentAttendanceList;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadAttendanceSummary(String date, String groupId, String role, String studentId) {
        isLoading.setValue(true);
        String authToken = "Bearer " + preferencesManager.getAccessToken();
        attendanceApi.getAttendanceSummary(authToken, date, groupId, role, studentId)
            .enqueue(new Callback<AttendanceSummary>() {
                @Override
                public void onResponse(Call<AttendanceSummary> call, Response<AttendanceSummary> response) {
                    isLoading.setValue(false);
                    if (response.isSuccessful() && response.body() != null) {
                        attendanceSummary.setValue(response.body());
                    } else {
                        errorMessage.setValue("Failed to load attendance summary");
                    }
                }

                @Override
                public void onFailure(Call<AttendanceSummary> call, Throwable t) {
                    isLoading.setValue(false);
                    errorMessage.setValue("Network error: " + t.getMessage());
                }
            });
    }

    public void loadStudentAttendanceList(String date, String groupId, String role, String studentId) {
        isLoading.setValue(true);
        String authToken = "Bearer " + preferencesManager.getAccessToken();
        attendanceApi.getStudentAttendanceList(authToken, date, groupId, role, studentId)
            .enqueue(new Callback<List<StudentAttendance>>() {
                @Override
                public void onResponse(Call<List<StudentAttendance>> call, Response<List<StudentAttendance>> response) {
                    isLoading.setValue(false);
                    if (response.isSuccessful() && response.body() != null) {
                        studentAttendanceList.setValue(response.body());
                    } else {
                        errorMessage.setValue("Failed to load student attendance list");
                    }
                }

                @Override
                public void onFailure(Call<List<StudentAttendance>> call, Throwable t) {
                    isLoading.setValue(false);
                    errorMessage.setValue("Network error: " + t.getMessage());
                }
            });
    }

    public void exportAttendance(String date, String groupId, String format, String role, String studentId) {
        isLoading.setValue(true);
        String authToken = "Bearer " + preferencesManager.getAccessToken();
        attendanceApi.exportAttendanceData(authToken, format, date, groupId, role, studentId)
            .enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    isLoading.setValue(false);
                    if (response.isSuccessful() && response.body() != null) {
                        // Handle successful export - response.body() contains download URL
                        errorMessage.setValue("Export completed successfully");
                    } else {
                        errorMessage.setValue("Failed to export attendance data");
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    isLoading.setValue(false);
                    errorMessage.setValue("Network error during export: " + t.getMessage());
                }
            });
    }
}
