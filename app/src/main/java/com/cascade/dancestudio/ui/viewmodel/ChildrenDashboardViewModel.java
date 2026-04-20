package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.remote.dto.BusinessModels;
import com.cascade.dancestudio.data.remote.dto.Game;
import com.cascade.dancestudio.data.remote.dto.UserBadge;
import com.cascade.dancestudio.data.repository.DashboardRepository;
import com.cascade.dancestudio.data.model.Skill;
import com.cascade.dancestudio.data.model.SkillProgress;
import com.cascade.dancestudio.data.model.Achievement;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class ChildrenDashboardViewModel extends ViewModel {

    private final DashboardRepository dashboardRepository;

    public final MutableLiveData<List<Child>> children = new MutableLiveData<>();
    public final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    public final MutableLiveData<String> error = new MutableLiveData<>();
    public final MutableLiveData<BusinessModels.ChildrenProfile> childrenProfile = new MutableLiveData<>();
    public final MutableLiveData<List<UserBadge>> badges = new MutableLiveData<>();
    public final MutableLiveData<List<Game>> games = new MutableLiveData<>();
    public final MutableLiveData<List<com.cascade.dancestudio.data.model.Skill>> skills = new MutableLiveData<>();
    public final MutableLiveData<List<SkillProgress>> skillsProgress = new MutableLiveData<>();
    public final MutableLiveData<List<Achievement>> achievements = new MutableLiveData<>();

    @Inject
    public ChildrenDashboardViewModel(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }

    public void loadChildren() {
        isLoading.setValue(true);
        error.setValue(null);

        
        
        
        
        
        
        
        

        
        children.setValue(new java.util.ArrayList<>());
        isLoading.setValue(false);
    }

    public LiveData<List<Child>> getChildren() {
        return children;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getError() {
        return error;
    }

    public void launchGame(String gameId) {
        // TODO: Implement game launching logic
    }

    public void loadSkillsProgress() {
        // TODO: Load skills progress from repository
        // For now, set dummy data
        List<SkillProgress> dummySkills = new java.util.ArrayList<>();
        dummySkills.add(new SkillProgress("Dance Basics", 3, 75, "Master the fundamentals"));
        dummySkills.add(new SkillProgress("Rhythm", 2, 50, "Improve timing"));
        dummySkills.add(new SkillProgress("Flexibility", 4, 90, "Enhance body control"));
        skillsProgress.setValue(dummySkills);
    }

    public void loadAchievements() {
        // TODO: Load achievements from repository
        // For now, set dummy data
        List<Achievement> dummyAchievements = new java.util.ArrayList<>();
        dummyAchievements.add(new Achievement("first_class", "First Class", "Completed your first dance class", "icon1", true, System.currentTimeMillis(), "beginner"));
        dummyAchievements.add(new Achievement("perfect_attendance", "Perfect Attendance", "Attended all classes this month", "icon2", false, 0, "attendance"));
        achievements.setValue(dummyAchievements);
    }

    public static class Child {
        private final String id;
        private final String firstName;
        private final String lastName;
        private final String avatar;
        private final double attendanceRate;
        private final int points;
        private final String skillLevel;

        public Child(String id, String firstName, String lastName, String avatar,
                    double attendanceRate, int points, String skillLevel) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.avatar = avatar;
            this.attendanceRate = attendanceRate;
            this.points = points;
            this.skillLevel = skillLevel;
        }

        public String getId() { return id; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getName() { return firstName + " " + lastName; }
        public String getAvatar() { return avatar; }
        public double getAttendanceRate() { return attendanceRate; }
        public int getPoints() { return points; }
        public String getSkillLevel() { return skillLevel; }
    }


}


