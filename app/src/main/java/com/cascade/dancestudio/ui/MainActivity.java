package com.cascade.dancestudio.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.annotation.SuppressLint;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.ActivityMainBinding;

import com.cascade.dancestudio.ui.viewmodel.MainViewModel;
import com.cascade.dancestudio.ui.viewmodel.AuthViewModel;
import com.cascade.dancestudio.utils.LocaleManager;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Locale;
import javax.inject.Inject;


@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MainViewModel viewModel;
    private AuthViewModel authViewModel;

    @Inject
    LocaleManager localeManager;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleManager.initializeLanguageEarly(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        viewModel = new androidx.lifecycle.ViewModelProvider(this).get(MainViewModel.class);
        authViewModel = new androidx.lifecycle.ViewModelProvider(this).get(AuthViewModel.class);

        // Handle login intent extras to ensure authentication state
        handleLoginIntent();

        // Set up the Toolbar as the ActionBar
        setSupportActionBar(binding.toolbar);

        setupSystemBars();

        setupNavigation();
        observeViewModel();

        // Only refresh auth state if we didn't come from login
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("user_id")) {
            viewModel.refreshAuthState();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Only refresh auth state if we're not currently authenticated
        // This prevents overriding the authenticated state set by LoginFragment
        if (viewModel.authState.getValue() != MainViewModel.AuthState.AUTHENTICATED) {
            viewModel.refreshAuthState();
        }
    }

    @SuppressLint("WrongConstant")
    private void setupSystemBars() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            if (getWindow().getInsetsController() != null) {
                getWindow().getInsetsController().hide(
                    WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars()
                );
                getWindow().getInsetsController().setSystemBarsBehavior(
                    android.view.WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                );
            }
        } else {
            @SuppressWarnings("DEPRECATION")
            int uiOptions = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
            getWindow().getDecorView().setSystemUiVisibility(uiOptions);
        }
    }

    private void setupNavigation() {
        // Navigation will be set up after role determination in updateNavigationForRole
        // This prevents issues with initial navigation graph setup
    }

    private void observeViewModel() {

        viewModel.authState.observe(this, state -> {
            if (state == MainViewModel.AuthState.AUTHENTICATED) {
                // Load studios when authenticated
                viewModel.loadStudios();
                // Navigation to dashboard will happen after role determination in userRole observer
            } else if (state == MainViewModel.AuthState.NOT_AUTHENTICATED) {
                // Navigation will handle showing login screen via startDestination
            } else if (state == MainViewModel.AuthState.LOADING) {

            }
        });


        viewModel.userRole.observe(this, role -> {
            updateNavigationForRole(role);
            // Explicitly navigate to the appropriate dashboard after setting the graph
            if (viewModel.authState.getValue() == MainViewModel.AuthState.AUTHENTICATED) {
                navigateToDashboardAfterAuth();
            }
        });
    }

    public void updateNavigationForRole(String role) {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
            .findFragmentById(R.id.nav_host_fragment);
        androidx.navigation.NavController navController = navHostFragment.getNavController();

        // Set the correct navigation graph based on role
        int graphId;
        if ("super_admin".equals(role)) {
            graphId = R.navigation.super_admin_navigation;  // Use super admin navigation for super admin
        } else if ("admin".equals(role)) {
            graphId = R.navigation.admin_navigation;
        } else if ("teacher".equals(role)) {
            graphId = R.navigation.teacher_navigation;
        } else if ("parent".equals(role)) {
            graphId = R.navigation.parent_navigation;
        } else if ("child".equals(role)) {
            graphId = R.navigation.child_navigation;
        } else {
            graphId = R.navigation.main_navigation;
        }
        navController.setGraph(graphId);

        android.view.Menu menu = binding.bottomNavigation.getMenu();

        menu.clear();

        int dashboardId;
        if ("child".equals(role)) {
            dashboardId = R.id.navigation_children_dashboard;
            menu.add(0, dashboardId, 0, R.string.title_dashboard)
                .setIcon(R.drawable.ic_dashboard);
            menu.add(0, R.id.navigation_games, 0, R.string.title_games)
                .setIcon(R.drawable.ic_games);
            menu.add(0, R.id.navigation_skills, 0, R.string.title_skills)
                .setIcon(R.drawable.ic_skills);
            menu.add(0, R.id.navigation_child_schedule, 0, R.string.title_schedule)
                .setIcon(R.drawable.ic_schedule);
            menu.add(0, R.id.navigation_child_chat, 0, R.string.title_chat)
                .setIcon(R.drawable.ic_chat);
            menu.add(0, R.id.navigation_child_profile, 0, R.string.title_profile)
                .setIcon(R.drawable.ic_profile);
        } else if ("parent".equals(role)) {
            dashboardId = R.id.navigation_parents_dashboard;
            menu.add(0, dashboardId, 0, R.string.title_dashboard)
                .setIcon(R.drawable.ic_dashboard);
            menu.add(0, R.id.navigation_schedule, 0, R.string.title_schedule)
                .setIcon(R.drawable.ic_schedule);
            menu.add(0, R.id.navigation_gallery, 0, R.string.title_gallery)
                .setIcon(R.drawable.ic_gallery);
            menu.add(0, R.id.navigation_profile, 0, R.string.title_profile)
                .setIcon(R.drawable.ic_profile);
        } else if ("teacher".equals(role)) {
            dashboardId = R.id.navigation_teachers_dashboard;
            menu.add(0, dashboardId, 0, R.string.title_dashboard)
                .setIcon(R.drawable.ic_dashboard);
            menu.add(0, R.id.navigation_attendance, 0, R.string.title_attendance)
                .setIcon(R.drawable.ic_attendance);
            menu.add(0, R.id.navigation_teacher_chat, 0, R.string.title_chat)
                .setIcon(R.drawable.ic_chat);
            menu.add(0, R.id.navigation_teacher_gallery, 0, R.string.title_gallery)
                    .setIcon(R.drawable.ic_gallery);
            menu.add(0, R.id.navigation_teacher_profile, 0, R.string.title_profile)
                .setIcon(R.drawable.ic_profile);
        } else if ("admin".equals(role)) {
            dashboardId = R.id.navigation_admin_dashboard;
            menu.add(0, dashboardId, 0, R.string.title_dashboard)
                .setIcon(R.drawable.ic_dashboard);
            menu.add(0, R.id.navigation_users, 0, R.string.title_users)
                .setIcon(R.drawable.ic_users);
            menu.add(0, R.id.navigation_analytics, 0, R.string.title_analytics)
                .setIcon(R.drawable.ic_analytics);
            menu.add(0, R.id.navigation_profile, 0, R.string.title_profile)
                .setIcon(R.drawable.ic_profile);
        } else if ("super_admin".equals(role)) {
            dashboardId = R.id.navigation_super_admin_dashboard;
            menu.add(0, dashboardId, 0, R.string.title_dashboard)
                .setIcon(R.drawable.ic_dashboard);
            menu.add(0, R.id.navigation_users, 0, R.string.title_users)
                .setIcon(R.drawable.ic_users);
            menu.add(0, R.id.navigation_analytics, 0, R.string.title_analytics)
                .setIcon(R.drawable.ic_analytics);
            menu.add(0, R.id.navigation_settings, 0, R.string.title_settings)
                .setIcon(R.drawable.ic_settings);
        } else {
            dashboardId = R.id.navigation_dashboard;
            menu.add(0, dashboardId, 0, R.string.title_dashboard)
                .setIcon(R.drawable.ic_dashboard);
            menu.add(0, R.id.navigation_schedule, 0, R.string.title_schedule)
                .setIcon(R.drawable.ic_schedule);
            menu.add(0, R.id.navigation_chat, 0, R.string.title_chat)
                .setIcon(R.drawable.ic_chat);
            menu.add(0, R.id.navigation_gallery, 0, R.string.title_gallery)
                    .setIcon(R.drawable.ic_gallery);
            menu.add(0, R.id.navigation_profile, 0, R.string.title_profile)
                .setIcon(R.drawable.ic_profile);
        }

        // Set up navigation with bottom navigation view
        NavigationUI.setupWithNavController(binding.bottomNavigation, navController);

        // Update AppBarConfiguration with the correct dashboard ID
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
            dashboardId
        ).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        // Set up destination changed listener to hide/show bottom navigation
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            if (destination.getId() == R.id.navigation_login ||
                destination.getId() == R.id.navigation_register ||
                destination.getId() == R.id.navigation_splash) {
                binding.bottomNavigation.setVisibility(View.GONE);
            } else {
                binding.bottomNavigation.setVisibility(View.VISIBLE);
            }
        });
    }

    public void navigateToDashboardAfterAuth() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
            .findFragmentById(R.id.nav_host_fragment);
        androidx.navigation.NavController navController = navHostFragment.getNavController();

        // Navigate to the appropriate dashboard based on user role
        String role = viewModel.userRole.getValue();
        int destinationId;

        if ("child".equals(role)) {
            destinationId = R.id.navigation_children_dashboard;
        } else if ("parent".equals(role)) {
            destinationId = R.id.navigation_parents_dashboard;
        } else if ("teacher".equals(role)) {
            destinationId = R.id.navigation_teachers_dashboard;
        } else if ("admin".equals(role)) {
            destinationId = R.id.navigation_admin_dashboard;
        } else if ("super_admin".equals(role)) {
            destinationId = R.id.navigation_super_admin_dashboard;
        } else {
            destinationId = R.id.navigation_dashboard;
        }

        // Only navigate if we're currently on splash screen
        if (navController.getCurrentDestination() != null &&
            navController.getCurrentDestination().getId() == R.id.navigation_splash) {
            navController.navigate(destinationId);
        }
    }

    public MainViewModel getViewModel() {
        return viewModel;
    }

    private void handleLoginIntent() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("user_id")) {
            // Extract user data from intent
            String userId = intent.getStringExtra("user_id");
            String userRole = intent.getStringExtra("user_role");
            String userEmail = intent.getStringExtra("user_email");
            String firstName = intent.getStringExtra("user_first_name");
            String lastName = intent.getStringExtra("user_last_name");
            String studioId = intent.getStringExtra("studio_id");

            // Force the MainViewModel to authenticated state
            viewModel.setAuthenticated();

            // Update ViewModel with user data
            viewModel.updateUserData(userId, userRole, studioId, firstName, lastName, userEmail);
        } else if (intent != null && "profile".equals(intent.getStringExtra("navigate_to"))) {
            // Handle navigation to profile from register fragment
            viewModel.setAuthenticated();
            viewModel.refreshAuthState();
            // Navigation will be handled in observeViewModel when role is determined
        }
    }
}


