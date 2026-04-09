package com.example.courseapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseapp.adapter.CourseAdapter;
import com.example.courseapp.data.CourseDataProvider;
import com.example.courseapp.model.Course;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.Chip;

import java.util.List;

/**
 * STEP 4: HomeActivity - Main dashboard after login
 * Shows greeting, search, categories, popular courses, and quick actions
 * 
 * Navigation FROM: LoginActivity
 * Navigation TO: CourseListActivity (View All / My Courses)
 *                CourseDetailActivity (click on course in RecyclerView)
 *                ProfileActivity (bottom nav / settings)
 *                EnrollActivity (click enroll on course card)
 */
public class HomeActivity extends AppCompatActivity implements View.OnClickListener {

    // Widget references
    private com.google.android.material.appbar.MaterialToolbar toolbarHome;
    private TextView tvGreeting;
    private TextView tvHomeSubtitle;
    private TextView tvEnrolledCount;
    private TextView tvViewAllCourses;
    private EditText etSearch;
    private Button btnSearch;
    private RecyclerView rvPopularCourses;
    private LinearLayout llMyCourses;
    private LinearLayout llNotifications;
    private LinearLayout llSettings;
    private BottomNavigationView bottomNavigation;

    // Category chips
    private Chip chipAll;
    private Chip chipProgramming;
    private Chip chipDesign;
    private Chip chipBusiness;
    private Chip chipScience;
    private Chip chipLanguage;

    // Adapter for popular courses
    private CourseAdapter courseAdapter;
    private String userEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Get user email from Intent
        userEmail = getIntent().getStringExtra("user_email");

        // Initialize all widgets
        initializeViews();

        // Setup toolbar
        setupToolbar();

        // Setup greeting
        setupGreeting();

        // Setup popular courses RecyclerView
        setupPopularCourses();

        // Setup click listeners
        setClickListeners();

        // Setup bottom navigation
        setupBottomNavigation();
    }

    /**
     * Initialize all widget references
     */
    private void initializeViews() {
        toolbarHome = findViewById(R.id.toolbarHome);
        tvGreeting = findViewById(R.id.tvGreeting);
        tvHomeSubtitle = findViewById(R.id.tvHomeSubtitle);
        tvEnrolledCount = findViewById(R.id.tvEnrolledCount);
        tvViewAllCourses = findViewById(R.id.tvViewAllCourses);
        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);
        rvPopularCourses = findViewById(R.id.rvPopularCourses);
        llMyCourses = findViewById(R.id.llMyCourses);
        llNotifications = findViewById(R.id.llNotifications);
        llSettings = findViewById(R.id.llSettings);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Category chips
        chipAll = findViewById(R.id.chipAll);
        chipProgramming = findViewById(R.id.chipProgramming);
        chipDesign = findViewById(R.id.chipDesign);
        chipBusiness = findViewById(R.id.chipBusiness);
        chipScience = findViewById(R.id.chipScience);
        chipLanguage = findViewById(R.id.chipLanguage);
    }

    /**
     * Setup toolbar with subtitle
     */
    private void setupToolbar() {
        setSupportActionBar(toolbarHome);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(true);
        }
    }

    /**
     * Setup personalized greeting using user email
     */
    private void setupGreeting() {
        // Extract name from email (part before @)
        String name = "Student";
        if (!TextUtils.isEmpty(userEmail) && userEmail.contains("@")) {
            name = userEmail.split("@")[0];
            // Capitalize first letter
            name = name.substring(0, 1).toUpperCase() + name.substring(1);
        }
        tvGreeting.setText(String.format("Hello, %s!", name));
        tvEnrolledCount.setText(String.format("Enrolled: %d courses", 3)); // Dummy count
    }

    /**
     * Setup RecyclerView with popular courses
     */
    private void setupPopularCourses() {
        // Get popular courses from dummy data
        List<Course> popularCourses = CourseDataProvider.getPopularCourses();

        // Set layout manager (LinearLayoutManager for vertical list)
        rvPopularCourses.setLayoutManager(new LinearLayoutManager(this));

        // Create and set adapter
        courseAdapter = new CourseAdapter(this, popularCourses);
        rvPopularCourses.setAdapter(courseAdapter);
    }

    /**
     * Set click listeners for all interactive elements
     */
    private void setClickListeners() {
        tvViewAllCourses.setOnClickListener(this);
        btnSearch.setOnClickListener(this);
        llMyCourses.setOnClickListener(this);
        llNotifications.setOnClickListener(this);
        llSettings.setOnClickListener(this);

        // Category chip click listeners
        chipAll.setOnClickListener(this);
        chipProgramming.setOnClickListener(this);
        chipDesign.setOnClickListener(this);
        chipBusiness.setOnClickListener(this);
        chipScience.setOnClickListener(this);
        chipLanguage.setOnClickListener(this);
    }

    /**
     * Setup bottom navigation bar
     */
    private void setupBottomNavigation() {
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                // Already on home
                return true;
            } else if (id == R.id.nav_courses) {
                // Navigate to CourseListActivity
                startActivity(new Intent(HomeActivity.this, CourseListActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                // Navigate to ProfileActivity
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                intent.putExtra("user_email", userEmail);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }

    /**
     * Handle all click events
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.tvViewAllCourses) {
            // View All clicked - navigate to CourseListActivity
            startActivity(new Intent(this, CourseListActivity.class));
        } else if (id == R.id.btnSearch) {
            // Search clicked
            performSearch();
        } else if (id == R.id.llMyCourses) {
            // My Courses clicked - navigate to CourseListActivity
            startActivity(new Intent(this, CourseListActivity.class));
        } else if (id == R.id.llNotifications) {
            // Notifications clicked - show info dialog
            showNotificationsDialog();
        } else if (id == R.id.llSettings) {
            // Settings clicked - navigate to ProfileActivity
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        } else if (id == R.id.chipAll) {
            filterCoursesByCategory("All Categories");
        } else if (id == R.id.chipProgramming) {
            filterCoursesByCategory("Programming");
        } else if (id == R.id.chipDesign) {
            filterCoursesByCategory("Design");
        } else if (id == R.id.chipBusiness) {
            filterCoursesByCategory("Business");
        } else if (id == R.id.chipScience) {
            filterCoursesByCategory("Science");
        } else if (id == R.id.chipLanguage) {
            filterCoursesByCategory("Language");
        }
    }

    /**
     * Perform search based on text in search EditText
     */
    private void performSearch() {
        String query = etSearch.getText().toString().trim().toLowerCase();
        if (TextUtils.isEmpty(query)) {
            Toast.makeText(this, "Please enter a search term", Toast.LENGTH_SHORT).show();
            return;
        }

        // Filter courses by name
        List<Course> allCourses = CourseDataProvider.getAllCourses();
        List<Course> filtered = new java.util.ArrayList<>();
        for (Course course : allCourses) {
            if (course.getName().toLowerCase().contains(query) ||
                course.getDescription().toLowerCase().contains(query) ||
                course.getCategory().toLowerCase().contains(query)) {
                filtered.add(course);
            }
        }

        if (filtered.isEmpty()) {
            Toast.makeText(this, "No courses found for \"" + query + "\"", Toast.LENGTH_SHORT).show();
        } else {
            // Update RecyclerView with filtered results
            courseAdapter.updateCourses(filtered);
            Toast.makeText(this, filtered.size() + " course(s) found", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Filter courses by selected category
     */
    private void filterCoursesByCategory(String category) {
        List<Course> filtered = CourseDataProvider.getCoursesByCategory(category);
        courseAdapter.updateCourses(filtered);
        Toast.makeText(this, "Showing: " + category, Toast.LENGTH_SHORT).show();
    }

    /**
     * Show notifications info dialog (AlertDialog)
     */
    private void showNotificationsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.home_notifications);
        builder.setMessage("You have 3 new notifications:\n\n" +
                "1. New course available: Machine Learning\n" +
                "2. Your enrollment in Java Programming confirmed\n" +
                "3. Special discount on Web Development - 20% off!");
        builder.setPositiveButton(R.string.ok, null);
        builder.setNegativeButton("Clear All", null);
        builder.show();
    }
}
