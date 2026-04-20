package com.cascade.dancestudio.data.repository;

import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.ui.viewmodel.AdminDashboardViewModel;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import javax.inject.Inject;

import javax.inject.Inject;

public class DashboardRepository {

    private DatabaseApi databaseApi;

    @Inject
    public DashboardRepository(DatabaseApi databaseApi) {
        this.databaseApi = databaseApi;
    }

    public CompletableFuture<AdminDashboardViewModel.StudioStats> getStudioStats(String studioId) {
        CompletableFuture<AdminDashboardViewModel.StudioStats> future = new CompletableFuture<>();

        // For single studio mode, always use Kaskad studio ID
        String kaskadStudioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;

        // TODO: Implement actual API calls to get studio statistics
        // For now, return mock data
        AdminDashboardViewModel.StudioStats stats = new AdminDashboardViewModel.StudioStats(150, 120, 25, 2500.0f, 80, 40, 30, "Premium", true);
        future.complete(stats);

        return future;
    }

    public CompletableFuture<List<AdminDashboardViewModel.RecentActivity>> getRecentActivities(String studioId) {
        CompletableFuture<List<AdminDashboardViewModel.RecentActivity>> future = new CompletableFuture<>();

        // For single studio mode, always use Kaskad studio ID
        String kaskadStudioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;

        // TODO: Implement actual API calls to get recent activities
        // For now, return mock data
        List<AdminDashboardViewModel.RecentActivity> activities = List.of(
            new AdminDashboardViewModel.RecentActivity("1", "User Registration", "New user registered", System.currentTimeMillis()),
            new AdminDashboardViewModel.RecentActivity("2", "Class Scheduled", "New class scheduled", System.currentTimeMillis() - 3600000),
            new AdminDashboardViewModel.RecentActivity("3", "Payment Received", "Monthly subscription payment", System.currentTimeMillis() - 7200000)
        );
        future.complete(activities);

        return future;
    }

    public CompletableFuture<AdminDashboardViewModel.SystemHealth> getSystemHealth(String studioId) {
        CompletableFuture<AdminDashboardViewModel.SystemHealth> future = new CompletableFuture<>();

        // For single studio mode, always use Kaskad studio ID
        String kaskadStudioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;

        // TODO: Implement actual API calls to get system health
        // For now, return mock data
        AdminDashboardViewModel.SystemHealth health = new AdminDashboardViewModel.SystemHealth();
        future.complete(health);

        return future;
    }
}
