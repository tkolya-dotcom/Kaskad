package com.cascade.dancestudio.ui.navigation;

import android.content.Context;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.local.PreferencesManager;
import dagger.hilt.android.AndroidEntryPoint;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Navigation manager for handling app navigation based on user roles
 */
@Singleton
public class NavigationManager {
    
    private final PreferencesManager preferencesManager;
    private final Context context;
    
    @Inject
    public NavigationManager(@ApplicationContext Context context, PreferencesManager preferencesManager) {
        this.context = context;
        this.preferencesManager = preferencesManager;
    }
    
    public void setupNavigation(NavHostFragment navHostFragment) {
        NavController navController = navHostFragment.getNavController();
        
        // Get user role and login status
        String userRole = preferencesManager.getUserRole();
        boolean isLoggedIn = preferencesManager.isLoggedIn();
        
        // Set up navigation graph based on user role
        if (!isLoggedIn) {
            navController.setGraph(R.navigation.auth_navigation);
        } else if ("child".equals(userRole)) {
            navController.setGraph(R.navigation.child_navigation);
        } else if ("parent".equals(userRole)) {
            navController.setGraph(R.navigation.parent_navigation);
        } else if ("teacher".equals(userRole)) {
            navController.setGraph(R.navigation.teacher_navigation);
        } else if ("admin".equals(userRole)) {
            navController.setGraph(R.navigation.admin_navigation);
        } else {
            navController.setGraph(R.navigation.auth_navigation);
        }
    }
    
    public void navigateToRoleBasedDashboard(NavController navController) {
        String userRole = preferencesManager.getUserRole();
        
        switch (userRole) {
            case "child":
                navController.navigate(R.id.navigation_children_dashboard);
                break;
            case "parent":
                navController.navigate(R.id.navigation_parents_dashboard);
                break;
            case "teacher":
                navController.navigate(R.id.navigation_teachers_dashboard);
                break;
            case "admin":
                navController.navigate(R.id.navigation_admin_dashboard);
                break;
        }
    }
    
    public void logout(NavController navController) {
        preferencesManager.clearAuthData();
        navController.setGraph(R.navigation.auth_navigation);
    }
}