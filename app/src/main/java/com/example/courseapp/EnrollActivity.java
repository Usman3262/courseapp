package com.example.courseapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.courseapp.data.CourseDataProvider;
import com.example.courseapp.model.Course;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

/**
 * STEP 7: EnrollActivity - Enrollment form with comprehensive validation
 * Fields: Name, Email, Phone, Course (AutoCompleteTextView), Experience (Spinner),
 *         Reason (multiline), Terms (CheckBox), Newsletter (CheckBox)
 * 
 * Navigation FROM: CourseDetailActivity / CourseListActivity / HomeActivity
 * Navigation TO: HomeActivity (on successful enrollment)
 */
public class EnrollActivity extends AppCompatActivity implements View.OnClickListener {

    // Widget references
    private MaterialToolbar toolbarEnroll;
    private TextView tvSelectedCourse;
    private EditText etFullName;
    private EditText etEmail;
    private EditText etPhone;
    private AutoCompleteTextView actvCourse;
    private Spinner spinnerExperience;
    private EditText etReason;
    private CheckBox cbTerms;
    private CheckBox cbNewsletter;
    private Button btnSubmit;
    private Button btnReset;
    private ProgressBar progressEnroll;

    // Course data
    private int courseId = -1;
    private String courseName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enroll);

        // Get course data from Intent
        courseId = getIntent().getIntExtra("course_id", -1);
        courseName = getIntent().getStringExtra("course_name");

        // If no course ID passed, try to get from CourseDataProvider
        if (courseId == -1) {
            // Default to first course
            courseId = 1;
            courseName = "Java Programming Masterclass";
        }

        // Initialize views
        initializeViews();

        // Setup toolbar
        setupToolbar();

        // Setup form with course data
        setupFormData();

        // Setup AutoCompleteTextView for course selection
        setupAutoCompleteCourse();

        // Setup Experience Spinner
        setupExperienceSpinner();

        // Set click listeners
        btnSubmit.setOnClickListener(this);
        btnReset.setOnClickListener(this);
    }

    /**
     * Initialize all widget references
     */
    private void initializeViews() {
        toolbarEnroll = findViewById(R.id.toolbarEnroll);
        tvSelectedCourse = findViewById(R.id.tvSelectedCourse);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        actvCourse = findViewById(R.id.actvCourse);
        spinnerExperience = findViewById(R.id.spinnerExperience);
        etReason = findViewById(R.id.etReason);
        cbTerms = findViewById(R.id.cbTerms);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnReset = findViewById(R.id.btnReset);
        progressEnroll = findViewById(R.id.progressEnroll);
    }

    /**
     * Setup toolbar with back button
     */
    private void setupToolbar() {
        setSupportActionBar(toolbarEnroll);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Pre-fill form with course data
     */
    private void setupFormData() {
        tvSelectedCourse.setText("Course: " + courseName);
        actvCourse.setText(courseName, false);
    }

    /**
     * Setup AutoCompleteTextView with all course names
     */
    private void setupAutoCompleteCourse() {
        List<Course> allCourses = CourseDataProvider.getAllCourses();
        String[] courseNames = new String[allCourses.size()];
        for (int i = 0; i < allCourses.size(); i++) {
            courseNames[i] = allCourses.get(i).getName();
        }

        // ArrayAdapter for AutoCompleteTextView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                courseNames
        );
        actvCourse.setAdapter(adapter);
        actvCourse.setThreshold(1); // Show suggestions after 1 character
    }

    /**
     * Setup Experience level Spinner
     */
    private void setupExperienceSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.experience_levels,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerExperience.setAdapter(adapter);
    }

    /**
     * Handle button clicks
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnSubmit) {
            // Submit button - validate form
            validateAndSubmit();
        } else if (id == R.id.btnReset) {
            // Reset button - clear all fields
            resetForm();
        }
    }

    /**
     * Validate all form fields and submit enrollment
     */
    private void validateAndSubmit() {
        // Get all values
        String name = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String selectedCourse = actvCourse.getText().toString().trim();
        int experiencePos = spinnerExperience.getSelectedItemPosition();
        String reason = etReason.getText().toString().trim();
        boolean termsAccepted = cbTerms.isChecked();

        // Reset all errors
        clearErrors();

        boolean hasError = false;

        // 1. Validate Name (not empty, at least 2 characters)
        if (TextUtils.isEmpty(name) || name.length() < 2) {
            etFullName.setError(getString(R.string.enroll_error_name));
            etFullName.requestFocus();
            hasError = true;
        }

        // 2. Validate Email (format check)
        if (TextUtils.isEmpty(email) || !isValidEmail(email)) {
            etEmail.setError(getString(R.string.enroll_error_email));
            if (!hasError) etEmail.requestFocus();
            hasError = true;
        }

        // 3. Validate Phone (not empty, at least 10 digits)
        if (TextUtils.isEmpty(phone) || phone.length() < 10 || !phone.matches("[0-9+\\-\\s()]+")) {
            etPhone.setError(getString(R.string.enroll_error_phone));
            if (!hasError) etPhone.requestFocus();
            hasError = true;
        }

        // 4. Validate Course selection
        if (TextUtils.isEmpty(selectedCourse)) {
            actvCourse.setError(getString(R.string.enroll_error_course));
            if (!hasError) actvCourse.requestFocus();
            hasError = true;
        }

        // 5. Validate Experience level (must not be first item "Select Level")
        if (experiencePos == 0) {
            Toast.makeText(this, R.string.enroll_error_experience, Toast.LENGTH_SHORT).show();
            if (!hasError) spinnerExperience.requestFocus();
            hasError = true;
        }

        // 6. Validate Reason (min 10 characters)
        if (TextUtils.isEmpty(reason) || reason.length() < 10) {
            etReason.setError(getString(R.string.enroll_error_reason));
            if (!hasError) etReason.requestFocus();
            hasError = true;
        }

        // 7. Validate Terms checkbox
        if (!termsAccepted) {
            Toast.makeText(this, R.string.enroll_error_terms, Toast.LENGTH_SHORT).show();
            hasError = true;
        }

        // If any error, stop here
        if (hasError) {
            Toast.makeText(this, "Please fix the errors above", Toast.LENGTH_SHORT).show();
            return;
        }

        // All validations passed - show loading
        showLoading(true);

        // Simulate submission delay
        btnSubmit.postDelayed(new Runnable() {
            @Override
            public void run() {
                showLoading(false);

                // Show success dialog
                showSuccessDialog(name, selectedCourse);
            }
        }, 1500);
    }

    /**
     * Validate email format
     */
    private boolean isValidEmail(String email) {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        return email.matches(emailPattern);
    }

    /**
     * Clear all error messages from form fields
     */
    private void clearErrors() {
        etFullName.setError(null);
        etEmail.setError(null);
        etPhone.setError(null);
        actvCourse.setError(null);
        etReason.setError(null);
    }

    /**
     * Show/hide loading progress
     */
    private void showLoading(boolean show) {
        if (show) {
            progressEnroll.setVisibility(View.VISIBLE);
            btnSubmit.setEnabled(false);
            btnSubmit.setText(R.string.loading);
            btnReset.setEnabled(false);
        } else {
            progressEnroll.setVisibility(View.GONE);
            btnSubmit.setEnabled(true);
            btnSubmit.setText(R.string.enroll_submit);
            btnReset.setEnabled(true);
        }
    }

    /**
     * Show enrollment success dialog (AlertDialog)
     */
    private void showSuccessDialog(String name, String course) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.enroll_success);
        builder.setMessage("Congratulations, " + name + "!\n\n" +
                "You have successfully enrolled in:\n" + course + "\n\n" +
                "You will receive a confirmation email shortly.");
        builder.setIcon(R.drawable.ic_check);
        builder.setPositiveButton("Go to Home", new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                // Navigate back to HomeActivity
                Intent intent = new Intent(EnrollActivity.this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    /**
     * Reset/clear all form fields
     */
    private void resetForm() {
        etFullName.setText("");
        etEmail.setText("");
        etPhone.setText("");
        actvCourse.setText("");
        spinnerExperience.setSelection(0);
        etReason.setText("");
        cbTerms.setChecked(false);
        cbNewsletter.setChecked(false);
        clearErrors();
        Toast.makeText(this, "Form reset successfully", Toast.LENGTH_SHORT).show();
    }

    /**
     * Handle back button
     */
    @Override
    public void onBackPressed() {
        // Show confirmation if form has data
        if (!isFormEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("Discard Changes?")
                    .setMessage("Are you sure you want to leave? Your form data will be lost.")
                    .setPositiveButton(R.string.yes, new android.content.DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(android.content.DialogInterface dialog, int which) {
                            EnrollActivity.super.onBackPressed();
                        }
                    })
                    .setNegativeButton(R.string.no, null)
                    .show();
        } else {
            super.onBackPressed();
        }
    }

    /**
     * Check if the form is empty
     */
    private boolean isFormEmpty() {
        return TextUtils.isEmpty(etFullName.getText()) &&
                TextUtils.isEmpty(etEmail.getText()) &&
                TextUtils.isEmpty(etPhone.getText()) &&
                TextUtils.isEmpty(actvCourse.getText()) &&
                TextUtils.isEmpty(etReason.getText()) &&
                spinnerExperience.getSelectedItemPosition() == 0;
    }
}
