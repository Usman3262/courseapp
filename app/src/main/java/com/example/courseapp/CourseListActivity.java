package com.example.courseapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseapp.adapter.CourseAdapter;
import com.example.courseapp.data.CourseDataProvider;
import com.example.courseapp.model.Course;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * STEP 5: CourseListActivity - Displays all courses in a RecyclerView
 * Features: Category filter (Spinner), Sort (Spinner), scroll-to-top FAB
 * 
 * Navigation FROM: HomeActivity (View All / My Courses / bottom nav)
 * Navigation TO: CourseDetailActivity (click on course card)
 *                EnrollActivity (click enroll button on card)
 */
public class CourseListActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    // Widget references
    private MaterialToolbar toolbarCourseList;
    private Spinner spinnerCategory;
    private Spinner spinnerSort;
    private TextView tvCourseCount;
    private RecyclerView rvAllCourses;
    private LinearLayout llEmptyState;
    private FloatingActionButton fabScrollTop;

    // Adapter
    private CourseAdapter courseAdapter;
    private List<Course> currentCourses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_list);

        // Initialize views
        initializeViews();

        // Setup toolbar with back button
        setupToolbar();

        // Setup Spinners (filter and sort)
        setupSpinners();

        // Setup RecyclerView with all courses
        setupRecyclerView();

        // Setup FAB click listener
        fabScrollTop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Scroll RecyclerView to top
                rvAllCourses.smoothScrollToPosition(0);
                Toast.makeText(CourseListActivity.this, "Scrolled to top", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Initialize all widget references
     */
    private void initializeViews() {
        toolbarCourseList = findViewById(R.id.toolbarCourseList);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerSort = findViewById(R.id.spinnerSort);
        tvCourseCount = findViewById(R.id.tvCourseCount);
        rvAllCourses = findViewById(R.id.rvAllCourses);
        llEmptyState = findViewById(R.id.llEmptyState);
        fabScrollTop = findViewById(R.id.fabScrollTop);
    }

    /**
     * Setup toolbar with navigation icon (back arrow)
     */
    private void setupToolbar() {
        setSupportActionBar(toolbarCourseList);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }

    /**
     * Handle back arrow click on toolbar
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            // Navigate back to HomeActivity
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Setup category and sort spinners with adapters
     */
    private void setupSpinners() {
        // Category Spinner
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.course_categories,
                android.R.layout.simple_spinner_item
        );
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);
        spinnerCategory.setOnItemSelectedListener(this);

        // Sort Spinner
        ArrayAdapter<CharSequence> sortAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.sort_options,
                android.R.layout.simple_spinner_item
        );
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);
        spinnerSort.setOnItemSelectedListener(this);
    }

    /**
     * Setup RecyclerView with all courses
     */
    private void setupRecyclerView() {
        currentCourses = CourseDataProvider.getAllCourses();

        rvAllCourses.setLayoutManager(new LinearLayoutManager(this));
        courseAdapter = new CourseAdapter(this, currentCourses);
        rvAllCourses.setAdapter(courseAdapter);

        // Update course count
        updateCourseCount(currentCourses.size());
    }

    /**
     * Update the course count TextView
     */
    private void updateCourseCount(int count) {
        tvCourseCount.setText(String.format("%d courses available", count));

        // Show/hide empty state
        if (count == 0) {
            llEmptyState.setVisibility(View.VISIBLE);
            rvAllCourses.setVisibility(View.GONE);
        } else {
            llEmptyState.setVisibility(View.GONE);
            rvAllCourses.setVisibility(View.VISIBLE);
        }
    }

    /**
     * Handle spinner selection events
     */
    @Override
    public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
        int spinnerId = parent.getId();

        if (spinnerId == R.id.spinnerCategory) {
            // Category filter changed
            String selectedCategory = parent.getItemAtPosition(position).toString();
            filterByCategory(selectedCategory);
        } else if (spinnerId == R.id.spinnerSort) {
            // Sort option changed
            sortBy(position);
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // Do nothing
    }

    /**
     * Filter courses by selected category
     */
    private void filterByCategory(String category) {
        currentCourses = CourseDataProvider.getCoursesByCategory(category);
        courseAdapter.updateCourses(currentCourses);
        updateCourseCount(currentCourses.size());
        Toast.makeText(this, "Category: " + category, Toast.LENGTH_SHORT).show();
    }

    /**
     * Sort courses based on selected option
     * 0 = Sort By (default), 1 = Name A-Z, 2 = Name Z-A, 3 = Rating, 4 = Price
     */
    private void sortBy(int sortOption) {
        if (currentCourses == null || currentCourses.isEmpty()) return;

        List<Course> sorted = new ArrayList<>(currentCourses);

        switch (sortOption) {
            case 1: // Name A-Z
                Collections.sort(sorted, new Comparator<Course>() {
                    @Override
                    public int compare(Course c1, Course c2) {
                        return c1.getName().compareToIgnoreCase(c2.getName());
                    }
                });
                Toast.makeText(this, "Sorted: Name (A-Z)", Toast.LENGTH_SHORT).show();
                break;

            case 2: // Name Z-A
                Collections.sort(sorted, new Comparator<Course>() {
                    @Override
                    public int compare(Course c1, Course c2) {
                        return c2.getName().compareToIgnoreCase(c1.getName());
                    }
                });
                Toast.makeText(this, "Sorted: Name (Z-A)", Toast.LENGTH_SHORT).show();
                break;

            case 3: // Rating High-Low
                Collections.sort(sorted, new Comparator<Course>() {
                    @Override
                    public int compare(Course c1, Course c2) {
                        return Double.compare(Double.parseDouble(c2.getRating()), Double.parseDouble(c1.getRating()));
                    }
                });
                Toast.makeText(this, "Sorted: Rating (High-Low)", Toast.LENGTH_SHORT).show();
                break;

            case 4: // Price Low-High (simplified - just by string comparison)
                Collections.sort(sorted, new Comparator<Course>() {
                    @Override
                    public int compare(Course c1, Course c2) {
                        // "Free" comes first, otherwise compare numerically
                        if (c1.getPrice().equals("Free")) return -1;
                        if (c2.getPrice().equals("Free")) return 1;
                        double p1 = Double.parseDouble(c1.getPrice().replace("$", ""));
                        double p2 = Double.parseDouble(c2.getPrice().replace("$", ""));
                        return Double.compare(p1, p2);
                    }
                });
                Toast.makeText(this, "Sorted: Price (Low-High)", Toast.LENGTH_SHORT).show();
                break;

            default: // Default order
                sorted = CourseDataProvider.getAllCourses();
                Toast.makeText(this, "Default order", Toast.LENGTH_SHORT).show();
                break;
        }

        courseAdapter.updateCourses(sorted);
    }

    /**
     * Handle back button press
     */
    @Override
    public void onBackPressed() {
        // Navigate back to HomeActivity
        Intent intent = new Intent(this, HomeActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
