package com.cascade.dancestudio.data.remote;

import com.cascade.dancestudio.data.model.AttendanceSummary;
import com.cascade.dancestudio.data.model.StudentAttendance;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

public interface AttendanceApi {

    @GET("attendance/summary")
    Call<AttendanceSummary> getAttendanceSummary(
        @Header("Authorization") String authToken,
        @Query("date") String date,
        @Query("groupId") String groupId,
        @Query("role") String role,
        @Query("studentId") String studentId
    );

    @GET("attendance/students")
    Call<List<StudentAttendance>> getStudentAttendanceList(
        @Header("Authorization") String authToken,
        @Query("date") String date,
        @Query("groupId") String groupId,
        @Query("role") String role,
        @Query("studentId") String studentId
    );

    @GET("attendance/export")
    Call<String> exportAttendanceData(
        @Header("Authorization") String authToken,
        @Query("format") String format, // "excel" or "pdf"
        @Query("date") String date,
        @Query("groupId") String groupId,
        @Query("role") String role,
        @Query("studentId") String studentId
    );
}
