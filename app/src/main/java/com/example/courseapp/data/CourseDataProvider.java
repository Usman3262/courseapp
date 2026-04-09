package com.example.courseapp.data;

import com.example.courseapp.model.Course;

import java.util.ArrayList;
import java.util.List;

/**
 * STEP 5: CourseDataProvider - Provides hardcoded dummy data for all courses
 * No backend, no database - just static data for demonstration
 */
public class CourseDataProvider {

    /**
     * Returns a list of all available courses (dummy data)
     */
    public static List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();

        // Course 1: Java Programming
        Course javaCourse = new Course(
                1,
                "Java Programming Masterclass",
                "Learn Java from scratch and become a professional Java developer. " +
                        "This comprehensive course covers OOP, data structures, design patterns, " +
                        "and real-world projects.",
                "Dr. James Wilson",
                "60 hours",
                "4.8",
                3520,
                "$59.99",
                "Programming"
        );
        javaCourse.setSyllabus(new String[]{
                "Introduction to Java",
                "Object-Oriented Programming",
                "Data Structures & Algorithms",
                "File I/O and Exception Handling",
                "Collections Framework",
                "Multithreading",
                "Design Patterns",
                "Final Project"
        });
        javaCourse.setRequirements(new String[]{
                "No prior programming experience needed",
                "A computer with internet access",
                "Willingness to learn"
        });
        courses.add(javaCourse);

        // Course 2: Android Development
        Course androidCourse = new Course(
                2,
                "Android Development with Java",
                "Build real Android applications using Java. Learn Activities, " +
                        "Fragments, RecyclerView, Room Database, and publish your app " +
                        "to the Google Play Store.",
                "Sarah Chen",
                "45 hours",
                "4.7",
                2180,
                "$49.99",
                "Programming"
        );
        androidCourse.setSyllabus(new String[]{
                "Android Studio Setup",
                "Activities & Intents",
                "Layouts & UI Components",
                "RecyclerView & Adapters",
                "Fragments",
                "Room Database",
                "Networking with Retrofit",
                "Publishing to Play Store"
        });
        androidCourse.setRequirements(new String[]{
                "Basic Java knowledge required",
                "Android Studio installed",
                "Windows/Mac/Linux computer"
        });
        courses.add(androidCourse);

        // Course 3: Web Development
        Course webCourse = new Course(
                3,
                "Web Development Fundamentals",
                "Master HTML, CSS, and JavaScript from scratch. Build responsive " +
                        "websites and learn modern web development practices including " +
                        "Flexbox, Grid, and Bootstrap.",
                "Michael Brown",
                "35 hours",
                "4.6",
                4100,
                "$39.99",
                "Programming"
        );
        webCourse.setSyllabus(new String[]{
                "HTML5 Basics",
                "CSS3 Styling",
                "JavaScript Fundamentals",
                "Responsive Design",
                "Flexbox & Grid",
                "Bootstrap Framework",
                "Forms & Validation",
                "Final Project"
        });
        webCourse.setRequirements(new String[]{
                "No prior experience needed",
                "Text editor (VS Code recommended)",
                "Modern web browser"
        });
        courses.add(webCourse);

        // Course 4: Python for Data Science
        Course pythonCourse = new Course(
                4,
                "Python for Data Science",
                "Learn Python programming for data analysis, visualization, " +
                        "and machine learning. Covers NumPy, Pandas, Matplotlib, " +
                        "and Scikit-learn.",
                "Dr. Emily Zhang",
                "50 hours",
                "4.9",
                5200,
                "$69.99",
                "Science"
        );
        pythonCourse.setSyllabus(new String[]{
                "Python Basics",
                "NumPy Arrays",
                "Pandas DataFrames",
                "Data Visualization with Matplotlib",
                "Statistical Analysis",
                "Machine Learning with Scikit-learn",
                "Real-world Projects",
                "Capstone Project"
        });
        pythonCourse.setRequirements(new String[]{
                "Basic math knowledge",
                "No programming experience required",
                "Computer with Python installed"
        });
        courses.add(pythonCourse);

        // Course 5: UI/UX Design
        Course uiCourse = new Course(
                5,
                "UI/UX Design Principles",
                "Learn the fundamentals of user interface and user experience design. " +
                        "Master Figma, wireframing, prototyping, and user research " +
                        "methodologies.",
                "Lisa Anderson",
                "30 hours",
                "4.5",
                1890,
                "$44.99",
                "Design"
        );
        uiCourse.setSyllabus(new String[]{
                "Design Thinking",
                "User Research Methods",
                "Wireframing",
                "Prototyping with Figma",
                "Color Theory & Typography",
                "Usability Testing",
                "Design Systems",
                "Portfolio Project"
        });
        uiCourse.setRequirements(new String[]{
                "Creative mindset",
                "Figma account (free)",
                "No design experience needed"
        });
        courses.add(uiCourse);

        // Course 6: Business Analytics
        Course businessCourse = new Course(
                6,
                "Business Analytics Basics",
                "Understand data-driven decision making in business. Learn Excel, " +
                        "SQL, Tableau, and statistical analysis for business intelligence.",
                "Robert Taylor",
                "25 hours",
                "4.4",
                1450,
                "$34.99",
                "Business"
        );
        businessCourse.setSyllabus(new String[]{
                "Introduction to Business Analytics",
                "Excel for Analytics",
                "SQL Fundamentals",
                "Tableau Visualization",
                "Statistical Methods",
                "Predictive Analytics",
                "Case Studies",
                "Final Presentation"
        });
        businessCourse.setRequirements(new String[]{
                "Basic Excel knowledge",
                "Understanding of business concepts",
                "Tableau Public (free)"
        });
        courses.add(businessCourse);

        // Course 7: Machine Learning
        Course mlCourse = new Course(
                7,
                "Machine Learning Introduction",
                "Dive into the world of ML. Learn supervised learning, unsupervised learning, " +
                        "neural networks, and deep learning with hands-on Python projects.",
                "Dr. Alan Kumar",
                "55 hours",
                "4.7",
                2800,
                "$79.99",
                "Science"
        );
        mlCourse.setSyllabus(new String[]{
                "ML Fundamentals",
                "Supervised Learning",
                "Unsupervised Learning",
                "Neural Networks",
                "Deep Learning with TensorFlow",
                "Natural Language Processing",
                "Computer Vision",
                "Capstone ML Project"
        });
        mlCourse.setRequirements(new String[]{
                "Python programming basics",
                "Linear algebra fundamentals",
                "Statistics knowledge helpful"
        });
        courses.add(mlCourse);

        // Course 8: Spanish for Beginners
        Course spanishCourse = new Course(
                8,
                "Spanish for Beginners",
                "Learn conversational Spanish from scratch. Master grammar, " +
                        "vocabulary, pronunciation, and cultural insights for " +
                        "everyday communication.",
                "Maria Garcia",
                "20 hours",
                "4.6",
                3100,
                "Free",
                "Language"
        );
        spanishCourse.setSyllabus(new String[]{
                "Spanish Alphabet & Pronunciation",
                "Basic Greetings & Phrases",
                "Numbers & Time",
                "Common Verbs",
                "Daily Conversations",
                "Travel Spanish",
                "Grammar Basics",
                "Cultural Notes"
        });
        spanishCourse.setRequirements(new String[]{
                "No prior Spanish knowledge",
                "15-30 minutes daily practice",
                "Open mind to learn"
        });
        courses.add(spanishCourse);

        return courses;
    }

    /**
     * Returns a single course by its ID
     */
    public static Course getCourseById(int id) {
        for (Course course : getAllCourses()) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    /**
     * Filters courses by category
     */
    public static List<Course> getCoursesByCategory(String category) {
        List<Course> filtered = new ArrayList<>();
        if (category == null || category.equals("All Categories")) {
            return getAllCourses();
        }
        for (Course course : getAllCourses()) {
            if (course.getCategory().equals(category)) {
                filtered.add(course);
            }
        }
        return filtered;
    }

    /**
     * Returns only popular courses (rating >= 4.5)
     */
    public static List<Course> getPopularCourses() {
        List<Course> popular = new ArrayList<>();
        for (Course course : getAllCourses()) {
            if (Double.parseDouble(course.getRating()) >= 4.5) {
                popular.add(course);
            }
        }
        return popular;
    }
}
