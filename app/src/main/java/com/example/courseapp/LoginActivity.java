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
 * STEP 3: LoginActivity - User login screen with form validation
 * Validates email format and password fields
 * On successful login, navigates to HomeActivity
 * 
 * Navigation: LoginActivity -> HomeActivity (on success)
 *             LoginActivity -> SignUp (TextView click - shows dialog)
 */
public class LoginActivity extends AppCompatActivity implements View.OnClickListener {

    // Widget references
    private ImageView ivLoginLogo;
    private TextView tvLoginTitle;
    private TextView tvLoginSubtitle;
    private TextView tvForgotPassword;
    private TextView tvSignUp;
    private EditText etEmail;
    private EditText etPassword;
    private CheckBox cbRememberMe;
    private Button btnLogin;
    private ImageButton ibTogglePassword;
    private ProgressBar progressLogin;

    // Password visibility toggle
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize all widgets
        initializeViews();

        // Set click listeners
        setClickListeners();
    }

    /**
     * Initialize all widget references from the layout
     */
    private void initializeViews() {
        ivLoginLogo = findViewById(R.id.ivLoginLogo);
        tvLoginTitle = findViewById(R.id.tvLoginTitle);
        tvLoginSubtitle = findViewById(R.id.tvLoginSubtitle);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvSignUp = findViewById(R.id.tvSignUp);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        btnLogin = findViewById(R.id.btnLogin);
        ibTogglePassword = findViewById(R.id.ibTogglePassword);
        progressLogin = findViewById(R.id.progressLogin);
    }

    /**
     * Set onClickListeners for all interactive widgets
     */
    private void setClickListeners() {
        btnLogin.setOnClickListener(this);
        tvForgotPassword.setOnClickListener(this);
        tvSignUp.setOnClickListener(this);
        ibTogglePassword.setOnClickListener(this);
    }

    /**
     * Handle all click events
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnLogin) {
            // Login button clicked - validate and proceed
            attemptLogin();
        } else if (id == R.id.tvForgotPassword) {
            // Forgot password clicked - show info dialog
            showForgotPasswordDialog();
        } else if (id == R.id.tvSignUp) {
            // Sign up clicked - navigate to SignupActivity
            navigateToSignup();
        } else if (id == R.id.ibTogglePassword) {
            // Toggle password visibility
            togglePasswordVisibility();
        }
    }

    /**
     * Validate login form and navigate to HomeActivity
     */
    private void attemptLogin() {
        // Get input values
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validate empty fields
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, R.string.login_error_empty_fields, Toast.LENGTH_SHORT).show();

            // Set error on empty fields
            if (TextUtils.isEmpty(email)) {
                etEmail.setError(getString(R.string.login_error_empty_fields));
                etEmail.requestFocus();
            }
            if (TextUtils.isEmpty(password)) {
                etPassword.setError(getString(R.string.login_error_empty_fields));
                etPassword.requestFocus();
            }
            return;
        }

        // Validate email format
        if (!isValidEmail(email)) {
            Toast.makeText(this, R.string.login_error_invalid_email, Toast.LENGTH_SHORT).show();
            etEmail.setError(getString(R.string.login_error_invalid_email));
            etEmail.requestFocus();
            return;
        }

        // Validate password length (minimum 4 characters for demo)
        if (password.length() < 4) {
            Toast.makeText(this, "Password must be at least 4 characters", Toast.LENGTH_SHORT).show();
            etPassword.setError("Password too short");
            etPassword.requestFocus();
            return;
        }

        // Show loading progress
        showLoading(true);

        // Simulate login delay (1 second)
        btnLogin.postDelayed(new Runnable() {
            @Override
            public void run() {
                showLoading(false);

                // Login successful - show success toast
                Toast.makeText(LoginActivity.this, R.string.login_success, Toast.LENGTH_SHORT).show();

                // Navigate to HomeActivity using Intent
                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                // Pass user email to HomeActivity
                intent.putExtra("user_email", email);
                startActivity(intent);
                // Close LoginActivity so user can't go back
                finish();
            }
        }, 1000);
    }

    /**
     * Validates email format using regex
     */
    private boolean isValidEmail(String email) {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        return email.matches(emailPattern);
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
     * Show/hide login progress indicator
     */
    private void showLoading(boolean show) {
        if (show) {
            progressLogin.setVisibility(View.VISIBLE);
            btnLogin.setEnabled(false);
            btnLogin.setText(R.string.loading);
        } else {
            progressLogin.setVisibility(View.GONE);
            btnLogin.setEnabled(true);
            btnLogin.setText(R.string.login_button);
        }
    }

    /**
     * Show forgot password info dialog (AlertDialog)
     */
    private void showForgotPasswordDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Forgot Password");
        builder.setMessage("Please contact support at support@courseapp.com to reset your password.");
        builder.setPositiveButton(R.string.ok, null);
        builder.show();
    }

    /**
     * Navigate to SignupActivity
     */
    private void navigateToSignup() {
        Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
        startActivity(intent);
    }
}
