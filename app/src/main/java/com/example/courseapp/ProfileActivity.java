package com.example.courseapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

/**
 * STEP 8: ProfileActivity - User profile display and settings
 * Shows: avatar, name, email, phone, stats, progress bar
 * Settings: notifications switch, dark mode switch, language spinner, pace seekbar
 * 
 * Navigation FROM: HomeActivity (bottom nav / settings)
 * Navigation TO: LoginActivity (on logout)
 */
public class ProfileActivity extends AppCompatActivity implements View.OnClickListener,
        SeekBar.OnSeekBarChangeListener, AdapterView.OnItemSelectedListener {

    // Widget references
    private MaterialToolbar toolbarProfile;
    private ImageView ivAvatar;
    private TextView tvName;
    private TextView tvEmail;
    private TextView tvPhone;
    private TextView tvMemberSince;
    private TextView tvEnrolledCount;
    private TextView tvCompletedCount;
    private TextView tvInProgressCount;
    private TextView tvProgressPercent;
    private TextView tvPaceValue;
    private TextView tvVersion;
    private Button btnEditProfile;
    private Button btnLogout;
    private ProgressBar progressOverall;
    private Switch switchNotifications;
    private Switch switchDarkMode;
    private Spinner spinnerLanguage;
    private SeekBar seekBarPace;
    private LinearLayout llHelp;
    private LinearLayout llAbout;

    private String userEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Get user email from Intent
        userEmail = getIntent().getStringExtra("user_email");

        // Initialize views
        initializeViews();

        // Setup toolbar
        setupToolbar();

        // Populate profile data
        populateProfileData();

        // Setup settings widgets
        setupSettings();

        // Set click listeners
        setClickListeners();
    }

    /**
     * Initialize all widget references
     */
    private void initializeViews() {
        toolbarProfile = findViewById(R.id.toolbarProfile);
        ivAvatar = findViewById(R.id.ivAvatar);
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvMemberSince = findViewById(R.id.tvMemberSince);
        tvEnrolledCount = findViewById(R.id.tvEnrolledCount);
        tvCompletedCount = findViewById(R.id.tvCompletedCount);
        tvInProgressCount = findViewById(R.id.tvInProgressCount);
        tvProgressPercent = findViewById(R.id.tvProgressPercent);
        tvPaceValue = findViewById(R.id.tvPaceValue);
        tvVersion = findViewById(R.id.tvVersion);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnLogout = findViewById(R.id.btnLogout);
        progressOverall = findViewById(R.id.progressOverall);
        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        spinnerLanguage = findViewById(R.id.spinnerLanguage);
        seekBarPace = findViewById(R.id.seekBarPace);
        llHelp = findViewById(R.id.llHelp);
        llAbout = findViewById(R.id.llAbout);
    }

    /**
     * Setup toolbar with back button
     */
    private void setupToolbar() {
        setSupportActionBar(toolbarProfile);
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
     * Populate profile data (dummy data)
     */
    private void populateProfileData() {
        // Extract name from email
        String name = "Student";
        if (userEmail != null && userEmail.contains("@")) {
            name = userEmail.split("@")[0];
            name = name.substring(0, 1).toUpperCase() + name.substring(1);
        }

        tvName.setText(name);
        tvEmail.setText(userEmail != null ? userEmail : "student@courseapp.com");
        tvPhone.setText("+1 234 567 8900");
        tvMemberSince.setText("Member since January 2026");

        // Stats
        tvEnrolledCount.setText("3");
        tvCompletedCount.setText("1");
        tvInProgressCount.setText("2");

        // Progress bar
        progressOverall.setProgress(33);
        tvProgressPercent.setText("33% Complete");
    }

    /**
     * Setup settings widgets (switches, spinner, seekbar)
     */
    private void setupSettings() {
        // Language Spinner
        ArrayAdapter<CharSequence> languageAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.languages,
                android.R.layout.simple_spinner_item
        );
        languageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLanguage.setAdapter(languageAdapter);
        spinnerLanguage.setOnItemSelectedListener(this);

        // SeekBar for learning pace
        seekBarPace.setOnSeekBarChangeListener(this);
        tvPaceValue.setText(seekBarPace.getProgress() + "/10");

        // Switch listeners
        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked ? "Notifications enabled" : "Notifications disabled";
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked ? "Dark mode enabled (demo only)" : "Dark mode disabled";
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * Set click listeners
     */
    private void setClickListeners() {
        btnEditProfile.setOnClickListener(this);
        btnLogout.setOnClickListener(this);
        llHelp.setOnClickListener(this);
        llAbout.setOnClickListener(this);
    }

    /**
     * Handle click events
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnEditProfile) {
            // Edit profile - show info dialog
            showEditProfileDialog();
        } else if (id == R.id.btnLogout) {
            // Logout - show confirmation
            showLogoutConfirmation();
        } else if (id == R.id.llHelp) {
            // Help & Support
            showHelpDialog();
        } else if (id == R.id.llAbout) {
            // About
            showAboutDialog();
        }
    }

    /**
     * Show edit profile info dialog (AlertDialog)
     */
    private void showEditProfileDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.profile_edit);
        builder.setMessage("Profile editing feature is coming soon!\n\n" +
                "Current Profile:\n" +
                "Name: " + tvName.getText() + "\n" +
                "Email: " + tvEmail.getText() + "\n" +
                "Phone: " + tvPhone.getText());
        builder.setPositiveButton(R.string.ok, null);
        builder.show();
    }

    /**
     * Show logout confirmation dialog (AlertDialog)
     */
    private void showLogoutConfirmation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.profile_logout);
        builder.setMessage("Are you sure you want to logout?");
        builder.setPositiveButton(R.string.yes, new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                // Navigate to LoginActivity
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
                Toast.makeText(ProfileActivity.this, R.string.profile_logout_success, Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton(R.string.no, null);
        builder.show();
    }

    /**
     * Show help dialog (AlertDialog)
     */
    private void showHelpDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.profile_help);
        builder.setMessage("Contact us at:\n\n" +
                "Email: support@courseapp.com\n" +
                "Phone: +1 234 567 8900\n" +
                "Hours: Mon-Fri, 9AM-5PM");
        builder.setPositiveButton(R.string.ok, null);
        builder.show();
    }

    /**
     * Show about dialog (AlertDialog)
     */
    private void showAboutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.profile_about);
        builder.setMessage("CourseApp v1.0.0\n\n" +
                "A student course management application.\n" +
                "Browse courses, view details, and enroll in your favorite courses.\n\n" +
                "Built with Java and XML for Android.\n" +
                "© 2026 CourseApp. All rights reserved.");
        builder.setPositiveButton(R.string.ok, null);
        builder.show();
    }

    /**
     * SeekBar progress change listener
     */
    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        tvPaceValue.setText(progress + "/10");
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {
        // Optional: show toast when user starts touching
    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
        Toast.makeText(this, "Learning pace set to " + seekBar.getProgress() + "/10", Toast.LENGTH_SHORT).show();
    }

    /**
     * Spinner item selected listener
     */
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String selected = parent.getItemAtPosition(position).toString();
        Toast.makeText(this, "Language: " + selected, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // Do nothing
    }

    /**
     * Handle back button
     */
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
