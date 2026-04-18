package com.cascade.dancestudio.ui.auth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.activity.viewModels;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.lifecycleScope;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.ActivityLoginBinding;
import com.cascade.dancestudio.ui.MainActivity;
import com.cascade.dancestudio.ui.viewmodel.AuthViewModel;
import com.cascade.dancestudio.utils.LocaleManager;
import dagger.hilt.android.AndroidEntryPoint;
import kotlinx.coroutines.launch;

/**
 * Login activity for user authentication
 */
@AndroidEntryPoint
public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private AuthViewModel authViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize ViewModel
        authViewModel = new androidx.lifecycle.ViewModelProvider(this).get(AuthViewModel.class);

        setupClickListeners();
        observeViewModel();
    }

    private void setupClickListeners() {
        // Login button click
        binding.loginButton.setOnClickListener(v -> {
            String email = binding.emailInput.getText().toString().trim();
            String password = binding.passwordInput.getText().toString().trim();

            if (validateInputs(email, password)) {
                authViewModel.signIn(email, password);
            }
        });

        // Register button click
        binding.registerButton.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        // Forgot password click
        binding.forgotPasswordButton.setOnClickListener(v -> {
            // TODO: Implement forgot password flow
            Toast.makeText(this, "Forgot password not implemented", Toast.LENGTH_SHORT).show();
        });

        // Back button click
        binding.backButton.setOnClickListener(v -> {
            onBackPressed();
        });
    }

    private void observeViewModel() {
        // Observe authentication state
        authViewModel.authState.observe(this, state -> {
            if (state instanceof AuthViewModel.AuthState.Success) {
                // Authentication successful, navigate to main activity
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else if (state instanceof AuthViewModel.AuthState.Error) {
                AuthViewModel.AuthState.Error errorState = (AuthViewModel.AuthState.Error) state;
                // Show error message
                showError(errorState.message);
            } else if (state instanceof AuthViewModel.AuthState.Loading) {
                // Show loading state
                showLoading(true);
            }
        });
    }

    private boolean validateInputs(String email, String password) {
        if (TextUtils.isEmpty(email)) {
            binding.emailInputLayout.setError(getString(R.string.error_email_required));
            return false;
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailInputLayout.setError(getString(R.string.error_invalid_email));
            return false;
        }
        
        if (TextUtils.isEmpty(password)) {
            binding.passwordInputLayout.setError(getString(R.string.error_password_required));
            return false;
        }
        
        if (password.length() < 6) {
            binding.passwordInputLayout.setError(getString(R.string.error_password_too_short));
            return false;
        }
        
        // Clear previous errors
        binding.emailInputLayout.setError(null);
        binding.passwordInputLayout.setError(null);
        
        return true;
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        showLoading(false);
    }

    private void showLoading(boolean show) {
        binding.loginButton.setEnabled(!show);
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    // Handle back press
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}