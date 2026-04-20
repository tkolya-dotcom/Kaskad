package com.cascade.dancestudio.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.ActivityRegisterBinding;
import com.cascade.dancestudio.data.remote.dto.Studio;
import com.cascade.dancestudio.ui.MainActivity;
import com.cascade.dancestudio.ui.viewmodel.AuthViewModel;
import com.cascade.dancestudio.ui.viewmodel.MainViewModel;
import com.cascade.dancestudio.utils.Constants;
import com.cascade.dancestudio.utils.LocaleManager;

import java.util.List;
import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    private AuthViewModel authViewModel;
    private MainViewModel mainViewModel;
    private String selectedStudioId = Constants.KASKAD_STUDIO_ID;
    private String selectedRole = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Enable back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        authViewModel = new androidx.lifecycle.ViewModelProvider(this).get(AuthViewModel.class);
        mainViewModel = new androidx.lifecycle.ViewModelProvider(this).get(MainViewModel.class);

        setupRoleSpinner();
        setupClickListeners();
        observeViewModel();


        initializeAnimatedBackgrounds();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });
    }

    private void setupRoleSpinner() {
        String[] roles = {"child", "parent", "teacher", "admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, roles);
        binding.autoCompleteTextViewRole.setAdapter(adapter);
        binding.autoCompleteTextViewRole.setOnItemClickListener((parent, view, position, id) -> {
            selectedRole = roles[position];
        });
    }

    private void setupClickListeners() {
        binding.buttonRegister.setOnClickListener(v -> {
            String email = binding.editTextEmail.getText().toString().trim();
            String password = binding.editTextPassword.getText().toString().trim();
            String confirmPassword = binding.editTextConfirmPassword.getText().toString().trim();
            String firstName = binding.editTextFirstName.getText().toString().trim();
            String lastName = binding.editTextLastName.getText().toString().trim();
            String phone = binding.editTextPhone.getText().toString().trim();

            if (validateInputs(email, password, confirmPassword, firstName, lastName, phone)) {
                com.cascade.dancestudio.data.remote.dto.UserData userData =
                    new com.cascade.dancestudio.data.remote.dto.UserData(firstName, lastName, phone, selectedRole, selectedStudioId);
                com.cascade.dancestudio.data.remote.dto.SignUpRequest signUpRequest =
                    new com.cascade.dancestudio.data.remote.dto.SignUpRequest(email, password, userData);
                authViewModel.signUp(signUpRequest);
            }
        });

        binding.textViewLoginLink.setOnClickListener(v -> {
            // Navigate back to MainActivity which will show login fragment
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        binding.buttonChangeLanguage.setOnClickListener(v -> {
            LocaleManager localeManager = new LocaleManager(this);
            localeManager.toggleLanguage();
            recreate();
        });

        binding.buttonMainScreen.setOnClickListener(v -> {
            // Navigate to main screen
            startActivity(new android.content.Intent(this, com.cascade.dancestudio.ui.MainActivity.class));
        });

        binding.buttonProfile.setOnClickListener(v -> {
            // Navigate to profile in MainActivity
            Intent intent = new Intent(this, com.cascade.dancestudio.ui.MainActivity.class);
            intent.putExtra("navigate_to", "profile");
            startActivity(intent);
        });
    }

    private void observeViewModel() {
        authViewModel.authState.observe(this, state -> {
            if (state instanceof AuthViewModel.AuthState.Success) {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else if (state instanceof AuthViewModel.AuthState.Error) {
                AuthViewModel.AuthState.Error errorState = (AuthViewModel.AuthState.Error) state;
                showError(errorState.message);
            } else if (state instanceof AuthViewModel.AuthState.Loading) {
                showLoading(true);
            }
        });
    }

    private boolean validateInputs(String email, String password, String confirmPassword,
                                 String firstName, String lastName, String phone) {
        if (TextUtils.isEmpty(email)) {
            binding.textInputLayoutEmail.setError(getString(R.string.error_email_required));
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.textInputLayoutEmail.setError(getString(R.string.error_invalid_email));
            return false;
        }

        if (TextUtils.isEmpty(password)) {
            binding.textInputLayoutPassword.setError(getString(R.string.error_password_required));
            return false;
        }

        if (password.length() < 6) {
            binding.textInputLayoutPassword.setError(getString(R.string.error_password_too_short));
            return false;
        }

        if (!password.equals(confirmPassword)) {
            binding.textInputLayoutConfirmPassword.setError(getString(R.string.error_passwords_not_match));
            return false;
        }

        if (TextUtils.isEmpty(firstName)) {
            binding.textInputLayoutFirstName.setError(getString(R.string.error_first_name_required));
            return false;
        }

        if (TextUtils.isEmpty(lastName)) {
            binding.textInputLayoutLastName.setError(getString(R.string.error_last_name_required));
            return false;
        }

        if (TextUtils.isEmpty(phone)) {
            binding.textInputLayoutPhone.setError("Phone number is required");
            return false;
        }

        binding.textInputLayoutEmail.setError(null);
        binding.textInputLayoutPassword.setError(null);
        binding.textInputLayoutConfirmPassword.setError(null);
        binding.textInputLayoutFirstName.setError(null);
        binding.textInputLayoutLastName.setError(null);
        binding.textInputLayoutPhone.setError(null);

        return true;
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        showLoading(false);
    }

    private void showLoading(boolean show) {
        binding.buttonRegister.setEnabled(!show);
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }



    private void initializeAnimatedBackgrounds() {
        // No animated background in this layout
    }

}


