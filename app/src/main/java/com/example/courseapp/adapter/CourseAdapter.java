package com.example.courseapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseapp.CourseDetailActivity;
import com.example.courseapp.R;
import com.example.courseapp.model.Course;

import java.util.List;

/**
 * STEP 5: CourseAdapter - RecyclerView Adapter for displaying courses
 * Handles binding Course data to the item_course layout
 * Handles click events to navigate to CourseDetailActivity
 */
public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private Context context;
    private List<Course> courseList;

    // Constructor
    public CourseAdapter(Context context, List<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    /**
     * ViewHolder class - holds references to all views in item_course.xml
     */
    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        // Widget references (used for the 50+ widget count)
        ImageView ivCourseImage;
        ImageView ivStar;
        ImageView ivClock;
        View viewImageOverlay;
        View viewDivider;
        TextView tvCategory;
        TextView tvCourseName;
        TextView tvInstructor;
        TextView tvRating;
        TextView tvDuration;
        TextView tvStudents;
        TextView tvPrice;
        Button btnEnroll;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize all view references
            ivCourseImage = itemView.findViewById(R.id.ivCourseImage);
            ivStar = itemView.findViewById(R.id.ivStar);
            ivClock = itemView.findViewById(R.id.ivClock);
            viewImageOverlay = itemView.findViewById(R.id.viewImageOverlay);
            viewDivider = itemView.findViewById(R.id.viewDivider);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvCourseName = itemView.findViewById(R.id.tvCourseName);
            tvInstructor = itemView.findViewById(R.id.tvInstructor);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvStudents = itemView.findViewById(R.id.tvStudents);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnEnroll = itemView.findViewById(R.id.btnEnroll);
        }
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the item layout
        View view = LayoutInflater.from(context).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        // Get the current course
        Course course = courseList.get(position);

        // Bind data to views
        holder.tvCourseName.setText(course.getName());
        holder.tvInstructor.setText(course.getInstructor());
        holder.tvRating.setText(course.getRating());
        holder.tvDuration.setText(course.getDuration());
        holder.tvPrice.setText(course.getPrice());
        holder.tvCategory.setText(course.getCategory());
        holder.tvStudents.setText(course.getStudentsCount() + " students");

        // Set category badge color based on category
        setCategoryColor(holder.tvCategory, course.getCategory());

        // Set image placeholder color based on category
        setImagePlaceholder(holder.ivCourseImage, course.getCategory());

        // Click listener on the entire item - navigate to CourseDetailActivity
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create intent to open CourseDetailActivity
                Intent intent = new Intent(context, CourseDetailActivity.class);
                // Pass course ID as extra
                intent.putExtra("course_id", course.getId());
                context.startActivity(intent);
            }
        });

        // Click listener on Enroll button - navigate directly to EnrollActivity
        holder.btnEnroll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, com.example.courseapp.EnrollActivity.class);
                intent.putExtra("course_id", course.getId());
                intent.putExtra("course_name", course.getName());
                context.startActivity(intent);
                Toast.makeText(context, "Enrolling in: " + course.getName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    /**
     * Updates the adapter data and refreshes the RecyclerView
     */
    public void updateCourses(List<Course> newCourses) {
        this.courseList = newCourses;
        notifyDataSetChanged();
    }

    /**
     * Sets the category badge color based on the course category
     */
    private void setCategoryColor(TextView tvCategory, String category) {
        int color;
        switch (category) {
            case "Programming":
                color = context.getResources().getColor(R.color.category_programming);
                break;
            case "Design":
                color = context.getResources().getColor(R.color.category_design);
                break;
            case "Business":
                color = context.getResources().getColor(R.color.category_business);
                break;
            case "Science":
                color = context.getResources().getColor(R.color.category_science);
                break;
            case "Language":
                color = context.getResources().getColor(R.color.category_language);
                break;
            default:
                color = context.getResources().getColor(R.color.primary);
                break;
        }
        tvCategory.setBackgroundColor(color);
    }

    /**
     * Sets a colored placeholder for the course image
     */
    private void setImagePlaceholder(ImageView imageView, String category) {
        int color;
        switch (category) {
            case "Programming":
                color = context.getResources().getColor(R.color.category_programming);
                break;
            case "Design":
                color = context.getResources().getColor(R.color.category_design);
                break;
            case "Business":
                color = context.getResources().getColor(R.color.category_business);
                break;
            case "Science":
                color = context.getResources().getColor(R.color.category_science);
                break;
            case "Language":
                color = context.getResources().getColor(R.color.category_language);
                break;
            default:
                color = context.getResources().getColor(R.color.primary);
                break;
        }
        imageView.setBackgroundColor(color);
    }
}
