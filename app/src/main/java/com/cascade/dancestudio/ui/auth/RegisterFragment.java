package com.cascade.dancestudio.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.remote.dto.Studio;
import com.cascade.dancestudio.data.remote.dto.UserData;
import com.cascade.dancestudio.databinding.FragmentRegisterBinding;
import com.cascade.dancestudio.ui.viewmodel.AuthViewModel;
import com.cascade.dancestudio.ui.viewmodel.MainViewModel;
import com.cascade.dancestudio.utils.Constants;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class RegisterFragment extends Fragment {

    private FragmentRegisterBinding binding;
    private AuthViewModel viewModel;
    private MainViewModel mainViewModel;
    private List<Studio> studios = new ArrayList<>();
    private String selectedRole = "";
    private String selectedStudioId = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);
        mainViewModel = new ViewModelProvider(requireActivity()).get(MainViewModel.class);

        setupRoleSpinner();
        setupClickListeners();
        observeViewModel();

        // Set Kaskad studio ID as default for single studio mode
        selectedStudioId = Constants.KASKAD_STUDIO_ID;


    }

    private void setupRoleSpinner() {
        String[] roles = {"child", "parent", "teacher", "admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_dropdown_item_1line, roles);
        binding.autoCompleteTextViewRole.setAdapter(adapter);
        binding.autoCompleteTextViewRole.setOnItemClickListener((parent, view, position, id) -> {
            selectedRole = roles[position];
        });
    }

    // Studios are no longer loaded - Kaskad is hardcoded as the only studio

    // Removed setupStudioSpinner() method as it's no longer needed

    private void setupClickListeners() {
        binding.buttonRegister.setOnClickListener(v -> {
            if (validateInputs()) {
                performRegistration();
            }
        });

        binding.textViewLoginLink.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigate(R.id.action_register_to_login);
        });

        binding.buttonChangeLanguage.setOnClickListener(v -> {
            // Change language
            com.cascade.dancestudio.utils.LocaleManager localeManager = new com.cascade.dancestudio.utils.LocaleManager(getContext());
            String currentLanguage = localeManager.getCurrentLanguage();
            String newLanguage = "en".equals(currentLanguage) ? "ru" : "en";
            localeManager.setLanguage(newLanguage);
            getActivity().recreate();
        });

        binding.buttonMainScreen.setOnClickListener(v -> {
            // Navigate to main screen
            startActivity(new android.content.Intent(getActivity(), com.cascade.dancestudio.ui.MainActivity.class));
        });

        binding.buttonProfile.setOnClickListener(v -> {
            // Navigate to profile in MainActivity
            Intent intent = new Intent(getActivity(), com.cascade.dancestudio.ui.MainActivity.class);
            intent.putExtra("navigate_to", "profile");
            startActivity(intent);
        });
    }

    private boolean validateInputs() {
        String firstName = binding.editTextFirstName.getText().toString().trim();
        String lastName = binding.editTextLastName.getText().toString().trim();
        String phone = binding.editTextPhone.getText().toString().trim();
        String email = binding.editTextEmail.getText().toString().trim();
        String password = binding.editTextPassword.getText().toString().trim();
        String confirmPassword = binding.editTextConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(firstName)) {
            binding.textInputLayoutFirstName.setError("First name is required");
            return false;
        }

        if (TextUtils.isEmpty(lastName)) {
            binding.textInputLayoutLastName.setError("Last name is required");
            return false;
        }

        if (TextUtils.isEmpty(phone)) {
            binding.textInputLayoutPhone.setError("Phone number is required");
            return false;
        }

        if (TextUtils.isEmpty(email)) {
            binding.textInputLayoutEmail.setError(getString(R.string.error_email_required));
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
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

        if (TextUtils.isEmpty(selectedRole)) {
            binding.textInputLayoutRole.setError(getString(R.string.error_field_required));
            return false;
        }

        // Studio is now automatically set to Kaskad, no validation needed

        // Clear errors
        binding.textInputLayoutFirstName.setError(null);
        binding.textInputLayoutLastName.setError(null);
        binding.textInputLayoutPhone.setError(null);
        binding.textInputLayoutEmail.setError(null);
        binding.textInputLayoutPassword.setError(null);
        binding.textInputLayoutConfirmPassword.setError(null);
        binding.textInputLayoutRole.setError(null);

        return true;
    }

    private void performRegistration() {
        String firstName = binding.editTextFirstName.getText().toString().trim();
        String lastName = binding.editTextLastName.getText().toString().trim();
        String phone = binding.editTextPhone.getText().toString().trim();
        String email = binding.editTextEmail.getText().toString().trim();
        String password = binding.editTextPassword.getText().toString().trim();

        UserData userData = new UserData(firstName, lastName, phone, selectedRole, selectedStudioId);

        com.cascade.dancestudio.data.remote.dto.SignUpRequest signUpRequest =
            new com.cascade.dancestudio.data.remote.dto.SignUpRequest(email, password, userData);

        viewModel.signUp(signUpRequest);
    }

    private void observeViewModel() {
        viewModel.authState.observe(getViewLifecycleOwner(), state -> {
            if (state instanceof AuthViewModel.AuthState.Success) {
                // Update MainViewModel to authenticated state
                mainViewModel.setAuthenticated();
                mainViewModel.refreshAuthState();

                // Navigate to main activity
                startActivity(new android.content.Intent(getActivity(), com.cascade.dancestudio.ui.MainActivity.class));
                getActivity().finish();
            } else if (state instanceof AuthViewModel.AuthState.Error) {
                AuthViewModel.AuthState.Error errorState = (AuthViewModel.AuthState.Error) state;
                showError(errorState.message);
            } else if (state instanceof AuthViewModel.AuthState.Loading) {
                showLoading(true);
            }
        });
    }

    private void showError(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
        showLoading(false);
    }

    private void showLoading(boolean show) {
        binding.buttonRegister.setEnabled(!show);
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
