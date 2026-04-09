package com.example.courseapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;

import com.example.courseapp.data.CourseDataProvider;
import com.example.courseapp.model.Course;
import com.google.android.material.appbar.MaterialToolbar;

/**
 * STEP 6: CourseDetailActivity - Shows detailed information about a single course
 * Displays: name, description, instructor, rating, duration, price, syllabus, requirements
 * 
 * Navigation FROM: CourseListActivity / HomeActivity (click on course card)
 * Navigation TO: EnrollActivity (click "Enroll Now" button)
 */
public class CourseDetailActivity extends AppCompatActivity implements View.OnClickListener {

    // Widget references
    private MaterialToolbar toolbarCourseDetail;
    private ImageView ivCourseImage;
    private TextView tvCourseName;
    private TextView tvCategory;
    private TextView tvRating;
    private TextView tvStudents;
    private TextView tvDuration;
    private TextView tvPrice;
    private TextView tvPriceBottom;
    private TextView tvInstructor;
    private TextView tvDescription;
    private RatingBar ratingBar;
    private ListView lvSyllabus;
    private ListView lvRequirements;
    private Button btnEnrollNow;

    private Course course;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        // Get course ID from Intent
        int courseId = getIntent().getIntExtra("course_id", -1);

        // Fetch course data from dummy provider
        course = CourseDataProvider.getCourseById(courseId);

        if (course == null) {
            Toast.makeText(this, "Course not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Initialize views
        initializeViews();

        // Setup toolbar
        setupToolbar();

        // Populate views with course data
        populateCourseData();

        // Setup enroll button click listener
        btnEnrollNow.setOnClickListener(this);
    }

    /**
     * Initialize all widget references from layout
     */
    private void initializeViews() {
        toolbarCourseDetail = findViewById(R.id.toolbarCourseDetail);
        ivCourseImage = findViewById(R.id.ivCourseImage);
        tvCourseName = findViewById(R.id.tvCourseName);
        tvCategory = findViewById(R.id.tvCategory);
        tvRating = findViewById(R.id.tvRating);
        tvStudents = findViewById(R.id.tvStudents);
        tvDuration = findViewById(R.id.tvDuration);
        tvPrice = findViewById(R.id.tvPrice);
        tvPriceBottom = findViewById(R.id.tvPriceBottom);
        tvInstructor = findViewById(R.id.tvInstructor);
        tvDescription = findViewById(R.id.tvDescription);
        ratingBar = findViewById(R.id.ratingBar);
        lvSyllabus = findViewById(R.id.lvSyllabus);
        lvRequirements = findViewById(R.id.lvRequirements);
        btnEnrollNow = findViewById(R.id.btnEnrollNow);
    }

    /**
     * Setup toolbar with back button
     */
    private void setupToolbar() {
        setSupportActionBar(toolbarCourseDetail);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(course.getName());
        }
    }

    /**
     * Handle toolbar back button
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Populate all views with course data
     */
    private void populateCourseData() {
        // Basic info
        tvCourseName.setText(course.getName());
        tvCategory.setText(course.getCategory());
        tvInstructor.setText(course.getInstructor());
        tvDescription.setText(course.getDescription());
        tvDuration.setText(course.getDuration());
        tvRating.setText(course.getRating());
        tvStudents.setText(course.getStudentsCount() + " students");
        tvPrice.setText(course.getPrice());
        tvPriceBottom.setText(course.getPrice());

        // Set category badge color
        setCategoryColor(tvCategory, course.getCategory());

        // Set image placeholder color
        setImagePlaceholder(ivCourseImage, course.getCategory());

        // Set RatingBar
        float rating = Float.parseFloat(course.getRating());
        ratingBar.setRating(rating);

        // Setup Syllabus ListView with ArrayAdapter
        if (course.getSyllabus() != null) {
            ArrayAdapter<String> syllabusAdapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    course.getSyllabus()
            );
            lvSyllabus.setAdapter(syllabusAdapter);
        }

        // Setup Requirements ListView with ArrayAdapter
        if (course.getRequirements() != null) {
            ArrayAdapter<String> requirementsAdapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    course.getRequirements()
            );
            lvRequirements.setAdapter(requirementsAdapter);
        }
    }

    /**
     * Set the category badge background color
     */
    private void setCategoryColor(TextView tvCategory, String category) {
        int color;
        switch (category) {
            case "Programming":
                color = getResources().getColor(R.color.category_programming);
                break;
            case "Design":
                color = getResources().getColor(R.color.category_design);
                break;
            case "Business":
                color = getResources().getColor(R.color.category_business);
                break;
            case "Science":
                color = getResources().getColor(R.color.category_science);
                break;
            case "Language":
                color = getResources().getColor(R.color.category_language);
                break;
            default:
                color = getResources().getColor(R.color.primary);
                break;
        }
        tvCategory.setBackgroundColor(color);
    }

    /**
     * Set image placeholder background color
     */
    private void setImagePlaceholder(ImageView imageView, String category) {
        int color;
        switch (category) {
            case "Programming":
                color = getResources().getColor(R.color.category_programming);
                break;
            case "Design":
                color = getResources().getColor(R.color.category_design);
                break;
            case "Business":
                color = getResources().getColor(R.color.category_business);
                break;
            case "Science":
                color = getResources().getColor(R.color.category_science);
                break;
            case "Language":
                color = getResources().getColor(R.color.category_language);
                break;
            default:
                color = getResources().getColor(R.color.primary);
                break;
        }
        imageView.setBackgroundColor(color);
    }

    /**
     * Handle enroll button click
     */
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnEnrollNow) {
            // Show confirmation dialog before enrolling
            showEnrollConfirmationDialog();
        }
    }

    /**
     * Show enrollment confirmation dialog (AlertDialog)
     */
    private void showEnrollConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enroll in Course");
        builder.setMessage("Do you want to enroll in:\n\n" + course.getName() + "\n\n" +
                "Instructor: " + course.getInstructor() + "\n" +
                "Price: " + course.getPrice());
        builder.setPositiveButton("Enroll Now", new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                // Navigate to EnrollActivity with course data
                Intent intent = new Intent(CourseDetailActivity.this, EnrollActivity.class);
                intent.putExtra("course_id", course.getId());
                intent.putExtra("course_name", course.getName());
                startActivity(intent);
                Toast.makeText(CourseDetailActivity.this,
                        "Proceeding to enrollment form...", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton(R.string.cancel, null);
        builder.show();
    }

    /**
     * Handle back button press
     */
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
