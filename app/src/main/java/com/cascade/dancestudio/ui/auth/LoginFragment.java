package com.cascade.dancestudio.ui.auth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentLoginBinding;
import com.cascade.dancestudio.ui.MainActivity;
import com.cascade.dancestudio.ui.viewmodel.AuthViewModel;
import com.cascade.dancestudio.utils.LocaleManager;
import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private AuthViewModel authViewModel;

    private OnLoginListener onLoginListener;

    public interface OnLoginListener {
        void onLoginSuccess();
        void onLoginFailed(String message);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnLoginListener) {
            onLoginListener = (OnLoginListener) context;
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        onLoginListener = null;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        authViewModel = new androidx.lifecycle.ViewModelProvider(this).get(AuthViewModel.class);

        setupClickListeners();
        observeViewModel();
    }

    private void setupClickListeners() {
        binding.loginButton.setOnClickListener(v -> {
            String email = binding.emailInput.getText().toString().trim();
            String password = binding.passwordInput.getText().toString().trim();

            if (validateInputs(email, password)) {
                authViewModel.signIn(email, password);
            }
        });


        binding.registerButton.setOnClickListener(v -> {
            if (getActivity() != null) {
                startActivity(new Intent(getActivity(), RegisterActivity.class));
            }
        });


        binding.forgotPasswordButton.setOnClickListener(v -> {
            
            Toast.makeText(getContext(), "Forgot password not implemented", Toast.LENGTH_SHORT).show();
        });


        binding.backButton.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        });
    }

    private void observeViewModel() {

        authViewModel.authState.observe(getViewLifecycleOwner(), state -> {
            if (state instanceof AuthViewModel.AuthState.Success) {
                if (onLoginListener != null) {
                    onLoginListener.onLoginSuccess();
                } else {
                    if (getActivity() != null) {
                        startActivity(new Intent(getActivity(), MainActivity.class));
                        getActivity().finish();
                    }
                }
            } else if (state instanceof AuthViewModel.AuthState.Error) {
                AuthViewModel.AuthState.Error errorState = (AuthViewModel.AuthState.Error) state;

                showError(errorState.message);
            } else if (state instanceof AuthViewModel.AuthState.Loading) {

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
        

        binding.emailInputLayout.setError(null);
        binding.passwordInputLayout.setError(null);
        
        return true;
    }

    private void showError(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
        showLoading(false);
    }

    private void showLoading(boolean show) {
        binding.loginButton.setEnabled(!show);
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }
}
