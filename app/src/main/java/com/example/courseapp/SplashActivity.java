package com.example.courseapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * STEP 2: SplashActivity - First screen shown when app launches
 * Displays logo, app name, and loading indicator
 * Automatically navigates to LoginActivity after 3 seconds
 * 
 * Navigation: SplashActivity -> LoginActivity (after 3 second delay)
 */
public class SplashActivity extends AppCompatActivity {

    // Splash screen duration in milliseconds
    private static final int SPLASH_DELAY = 3000; // 3 seconds

    // Widget references
    private ImageView ivSplashLogo;
    private TextView tvSplashTitle;
    private TextView tvSplashTagline;
    private TextView tvLoading;
    private TextView tvVersion;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Initialize widgets
        initializeViews();

        // Show splash screen and navigate to LoginActivity after delay
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Create Intent to navigate to LoginActivity
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                // Close SplashActivity so user can't go back to it
                finish();
            }
        }, SPLASH_DELAY);
    }

    /**
     * Initialize all widget references from the layout
     */
    private void initializeViews() {
        ivSplashLogo = findViewById(R.id.ivSplashLogo);
        tvSplashTitle = findViewById(R.id.tvSplashTitle);
        tvSplashTagline = findViewById(R.id.tvSplashTagline);
        tvLoading = findViewById(R.id.tvLoading);
        tvVersion = findViewById(R.id.tvVersion);
        progressBar = findViewById(R.id.progressBar);
    }
}
