package com.example.courseapp.model;

/**
 * STEP 5: Course Model - Represents a single course with all its properties
 * This is the data class used throughout the app for dummy course data
 */
public class Course {

    private int id;
    private String name;
    private String description;
    private String instructor;
    private String duration;       // e.g., "40 hours"
    private String rating;         // e.g., "4.5"
    private int studentsCount;     // e.g., 1250
    private String price;          // e.g., "$49.99" or "Free"
    private String category;       // e.g., "Programming", "Design"
    private String imageUrl;       // placeholder URL or resource name
    private String[] syllabus;     // array of topics
    private String[] requirements; // array of prerequisites

    // Constructors
    public Course() {
    }

    public Course(int id, String name, String description, String instructor,
                  String duration, String rating, int studentsCount,
                  String price, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.instructor = instructor;
        this.duration = duration;
        this.rating = rating;
        this.studentsCount = studentsCount;
        this.price = price;
        this.category = category;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public int getStudentsCount() {
        return studentsCount;
    }

    public void setStudentsCount(int studentsCount) {
        this.studentsCount = studentsCount;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String[] getSyllabus() {
        return syllabus;
    }

    public void setSyllabus(String[] syllabus) {
        this.syllabus = syllabus;
    }

    public String[] getRequirements() {
        return requirements;
    }

    public void setRequirements(String[] requirements) {
        this.requirements = requirements;
    }

    @Override
    public String toString() {
        return name + " - " + instructor;
    }
}
