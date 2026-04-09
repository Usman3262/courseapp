package com.example.courseapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * SignupActivity - User registration screen with form validation
 * Validates name, email, phone, password matching, and terms acceptance
 * On successful signup, navigates to LoginActivity
 *
 * Navigation: SignupActivity -> LoginActivity (on success)
 *             SignupActivity -> LoginActivity (back navigation)
 */
public class SignupActivity extends AppCompatActivity implements View.OnClickListener {

    // Widget references
    private ImageView ivSignupLogo;
    private TextView tvSignupTitle;
    private TextView tvSignupSubtitle;
    private TextView tvLogin;
    private EditText etFullName;
    private EditText etEmail;
    private EditText etPhone;
    private EditText etPassword;
    private EditText etConfirmPassword;
    private CheckBox cbTerms;
    private CheckBox cbNewsletter;
    private Button btnSignup;
    private ImageButton ibTogglePassword;
    private ImageButton ibToggleConfirmPassword;
    private ProgressBar progressSignup;

    // Password visibility toggles
    private boolean isPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize all widgets
        initializeViews();

        // Set click listeners
        setClickListeners();
    }

    /**
     * Initialize all widget references from the layout
     */
    private void initializeViews() {
        ivSignupLogo = findViewById(R.id.ivSignupLogo);
        tvSignupTitle = findViewById(R.id.tvSignupTitle);
        tvSignupSubtitle = findViewById(R.id.tvSignupSubtitle);
        tvLogin = findViewById(R.id.tvLogin);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        cbTerms = findViewById(R.id.cbTerms);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        btnSignup = findViewById(R.id.btnSignup);
        ibTogglePassword = findViewById(R.id.ibTogglePassword);
        ibToggleConfirmPassword = findViewById(R.id.ibToggleConfirmPassword);
        progressSignup = findViewById(R.id.progressSignup);
    }

    /**
     * Set onClickListeners for all interactive widgets
     */
    private void setClickListeners() {
        btnSignup.setOnClickListener(this);
        tvLogin.setOnClickListener(this);
        ibTogglePassword.setOnClickListener(this);
        ibToggleConfirmPassword.setOnClickListener(this);
    }

    /**
     * Handle all click events
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnSignup) {
            // Signup button clicked - validate and proceed
            attemptSignup();
        } else if (id == R.id.tvLogin) {
            // Login link clicked - navigate back to LoginActivity
            navigateToLogin();
        } else if (id == R.id.ibTogglePassword) {
            // Toggle password visibility
            togglePasswordVisibility();
        } else if (id == R.id.ibToggleConfirmPassword) {
            // Toggle confirm password visibility
            toggleConfirmPasswordVisibility();
        }
    }

    /**
     * Validate signup form and navigate to LoginActivity
     */
    private void attemptSignup() {
        // Get input values
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();
        boolean termsAccepted = cbTerms.isChecked();

        // Validate empty fields
        if (TextUtils.isEmpty(fullName) || TextUtils.isEmpty(email) || 
            TextUtils.isEmpty(phone) || TextUtils.isEmpty(password) || 
            TextUtils.isEmpty(confirmPassword)) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show();

            // Set error on empty fields
            if (TextUtils.isEmpty(fullName)) {
                etFullName.setError("Full name is required");
                etFullName.requestFocus();
            } else if (TextUtils.isEmpty(email)) {
                etEmail.setError("Email is required");
                etEmail.requestFocus();
            } else if (TextUtils.isEmpty(phone)) {
                etPhone.setError("Phone number is required");
                etPhone.requestFocus();
            } else if (TextUtils.isEmpty(password)) {
                etPassword.setError("Password is required");
                etPassword.requestFocus();
            } else if (TextUtils.isEmpty(confirmPassword)) {
                etConfirmPassword.setError("Please confirm your password");
                etConfirmPassword.requestFocus();
            }
            return;
        }

        // Validate name length
        if (fullName.length() < 2) {
            Toast.makeText(this, "Name must be at least 2 characters", Toast.LENGTH_SHORT).show();
            etFullName.setError("Name too short");
            etFullName.requestFocus();
            return;
        }

        // Validate email format
        if (!isValidEmail(email)) {
            Toast.makeText(this, R.string.signup_error_invalid_email, Toast.LENGTH_SHORT).show();
            etEmail.setError(getString(R.string.signup_error_invalid_email));
            etEmail.requestFocus();
            return;
        }

        // Validate phone number (minimum 7 digits)
        if (!isValidPhone(phone)) {
            Toast.makeText(this, "Please enter a valid phone number", Toast.LENGTH_SHORT).show();
            etPhone.setError("Invalid phone number");
            etPhone.requestFocus();
            return;
        }

        // Validate password length (minimum 6 characters for signup)
        if (password.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            etPassword.setError("Password too short");
            etPassword.requestFocus();
            return;
        }

        // Validate password match
        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, R.string.signup_error_password_match, Toast.LENGTH_SHORT).show();
            etConfirmPassword.setError(getString(R.string.signup_error_password_match));
            etConfirmPassword.requestFocus();
            return;
        }

        // Validate terms acceptance
        if (!termsAccepted) {
            Toast.makeText(this, R.string.enroll_error_terms, Toast.LENGTH_SHORT).show();
            return;
        }

        // Show loading progress
        showLoading(true);

        // Simulate signup delay (1.5 seconds)
        btnSignup.postDelayed(new Runnable() {
            @Override
            public void run() {
                showLoading(false);

                // Signup successful - show success dialog
                showSignupSuccessDialog(fullName, email);
            }
        }, 1500);
    }

    /**
     * Show signup success dialog and navigate to LoginActivity
     */
    private void showSignupSuccessDialog(String fullName, String email) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.signup_success)
               .setMessage("Welcome, " + fullName + "! Your account has been created successfully.\n\nPlease login with your credentials.")
               .setPositiveButton("Go to Login", (dialog, which) -> {
                   // Navigate to LoginActivity with user credentials
                   Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                   intent.putExtra("user_email", email);
                   intent.putExtra("user_name", fullName);
                   startActivity(intent);
                   // Close SignupActivity so user can't go back
                   finish();
               })
               .setCancelable(false)
               .show();
    }

    /**
     * Navigate back to LoginActivity
     */
    private void navigateToLogin() {
        Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    /**
     * Validates email format using regex
     */
    private boolean isValidEmail(String email) {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        return email.matches(emailPattern);
    }

    /**
     * Validates phone number format
     */
    private boolean isValidPhone(String phone) {
        // Accept phone numbers with at least 7 digits (allowing +, -, spaces, parentheses)
        String phonePattern = "[\\+]?[0-9\\s\\-\\(\\)]{7,}";
        return phone.matches(phonePattern);
    }

    /**
     * Toggle password visibility between shown and hidden
     */
    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            // Hide password
            etPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            ibTogglePassword.setImageResource(R.drawable.ic_visibility);
            isPasswordVisible = false;
        } else {
            // Show password
            etPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            ibTogglePassword.setImageResource(R.drawable.ic_visibility_off);
            isPasswordVisible = true;
        }
        // Keep cursor at end
        etPassword.setSelection(etPassword.getText().length());
    }

    /**
     * Toggle confirm password visibility between shown and hidden
     */
    private void toggleConfirmPasswordVisibility() {
        if (isConfirmPasswordVisible) {
            // Hide confirm password
            etConfirmPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            ibToggleConfirmPassword.setImageResource(R.drawable.ic_visibility);
            isConfirmPasswordVisible = false;
        } else {
            // Show confirm password
            etConfirmPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            ibToggleConfirmPassword.setImageResource(R.drawable.ic_visibility_off);
            isConfirmPasswordVisible = true;
        }
        // Keep cursor at end
        etConfirmPassword.setSelection(etConfirmPassword.getText().length());
    }

    /**
     * Show/hide signup progress indicator
     */
    private void showLoading(boolean show) {
        if (show) {
            progressSignup.setVisibility(View.VISIBLE);
            btnSignup.setEnabled(false);
            btnSignup.setText(R.string.loading);
        } else {
            progressSignup.setVisibility(View.GONE);
            btnSignup.setEnabled(true);
            btnSignup.setText(R.string.signup_button);
        }
    }

    /**
     * Handle back button press - navigate to LoginActivity
     */
    @Override
    public void onBackPressed() {
        navigateToLogin();
    }
}
