# CourseApp - Navigation Flow Documentation (STEP 9)

## Complete Activity Navigation Map

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        COURSEAPP NAVIGATION FLOW                        │
└─────────────────────────────────────────────────────────────────────────┘

                    ┌─────────────────┐
                    │ SplashActivity  │  ← APP LAUNCH (Entry Point)
                    │  (3 sec delay)  │
                    └────────┬────────┘
                             │
                             │ Intent (auto-navigate after 3s)
                             │ finish() - can't go back
                             ▼
                    ┌─────────────────┐
                    │ LoginActivity   │  ← Login form with validation
                    │                 │     - Email format check
                    │                 │     - Password min length
                    └────────┬────────┘
                             │
                             │ Intent (on successful login)
                             │ putExtra("user_email", email)
                             │ finish() - can't go back
                             ▼
              ┌──────────────────────────────┐
              │       HomeActivity           │  ← Main Dashboard
              │                              │
              │  - Greeting card             │
              │  - Search bar                │
              │  - Category chips            │
              │  - Popular courses (RV)      │
              │  - Quick action buttons      │
              │  - Bottom Navigation         │
              └──┬─────────┬─────────┬───────┘
                 │         │         │
                 │         │         │ Bottom Nav
                 │         │         │
        View All │    My   │    Profile
        /Search  │ Courses │    Button
                 │         │
                 ▼         ▼         ▼
    ┌────────────────┐  ┌────────────────┐  ┌────────────────┐
    │CourseListAct.  │  │CourseListAct.  │  │ProfileActivity │
    │                │  │                │  │                │
    │ - All courses  │  │ - All courses  │  │ - Avatar       │
    │ - Filter       │  │ - Filter       │  │ - Stats        │
    │ - Sort         │  │ - Sort         │  │ - Settings     │
    │ - RecyclerView │  │ - RecyclerView │  │ - Switches     │
    └───┬────────────┘  └───┬────────────┘  │ - SeekBar      │
        │                   │               │ - Spinner      │
        │ Click course      │ Click course  │                │
        │ card              │ card          │                │
        ▼                   ▼               │
    ┌──────────────────────────┐            │
    │  CourseDetailActivity    │            │
    │                          │            │
    │  - Course image          │            │
    │  - Name, category        │            │
    │  - RatingBar             │            │
    │  - Description           │            │
    │  - Syllabus (ListView)   │            │
    │  - Requirements (ListView)            │
    │  - Enroll Now button     │            │
    └──────┬───────────────────┘            │
           │                                │
           │ "Enroll Now" click             │
           │ (AlertDialog confirmation)     │
           │                                │
           ▼                                │
    ┌──────────────────┐                    │
    │ EnrollActivity   │                    │
    │                  │                    │
    │ - Full Name      │                    │
    │ - Email          │                    │
    │ - Phone          │                    │
    │ - Course (ACTV)  │                    │
    │ - Exp (Spinner)  │                    │
    │ - Reason (ET)    │                    │
    │ - Terms (CB)     │                    │
    │ - Newsletter(CB) │                    │
    │                  │                    │
    │ Validation →     │                    │
    │ Success Dialog   │                    │
    └──────┬───────────┘                    │
           │                                │
           │ "Go to Home" click             │
           │ FLAG_ACTIVITY_CLEAR_TOP         │
           │                                │
           └────────────────────────────────┘
                          │
                          ▼
              (back to HomeActivity)


    ┌────────────────┐
    │ProfileActivity │  ← From HomeActivity bottom nav / settings
    │                │
    │ Edit Profile ──┤→ AlertDialog (info)
    │ Help ──────────┤→ AlertDialog (contact info)
    │ About ─────────┤→ AlertDialog (app info)
    │ Logout ────────┤→ AlertDialog (confirmation)
    │                │
    │   On Logout:   │
    │   Intent → LoginActivity
    │   FLAG_ACTIVITY_CLEAR_TOP
    │   FLAG_ACTIVITY_NEW_TASK
    └────────────────┘
```

## Navigation Summary Table

| From Activity | To Activity | Trigger | Intent Extras | Flags |
|---|---|---|---|---|
| SplashActivity | LoginActivity | 3-second timer | None | finish() |
| LoginActivity | HomeActivity | Login button (valid) | "user_email" | finish() |
| HomeActivity | CourseListActivity | View All / My Courses / Bottom Nav | None | None |
| HomeActivity | ProfileActivity | Settings / Bottom Nav | "user_email" | None |
| HomeActivity | CourseDetailActivity | Click course in RecyclerView | "course_id" | None |
| HomeActivity | EnrollActivity | Click enroll on course card | "course_id", "course_name" | None |
| CourseListActivity | CourseDetailActivity | Click course card | "course_id" | None |
| CourseListActivity | EnrollActivity | Click enroll button | "course_id", "course_name" | None |
| CourseListActivity | HomeActivity | Back button / Toolbar back | None | FLAG_ACTIVITY_CLEAR_TOP |
| CourseDetailActivity | EnrollActivity | Enroll Now button (confirmed) | "course_id", "course_name" | None |
| CourseDetailActivity | HomeActivity | Back button / Toolbar back | None | finish() |
| EnrollActivity | HomeActivity | Success dialog "Go to Home" | None | FLAG_ACTIVITY_CLEAR_TOP, finish() |
| ProfileActivity | LoginActivity | Logout (confirmed) | None | FLAG_ACTIVITY_CLEAR_TOP, FLAG_ACTIVITY_NEW_TASK, finish() |
| ProfileActivity | HomeActivity | Back button / Toolbar back | None | finish() |

## Key Navigation Patterns

### 1. Forward Navigation (Standard)
```java
Intent intent = new Intent(CurrentActivity.this, NextActivity.class);
intent.putExtra("key", value);
startActivity(intent);
```

### 2. Forward Navigation with Clear Back Stack
```java
Intent intent = new Intent(CurrentActivity.this, NextActivity.class);
intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
startActivity(intent);
finish();
```

### 3. Back Navigation (Toolbar)
```java
@Override
public boolean onOptionsItemSelected(MenuItem item) {
    if (item.getItemId() == android.R.id.home) {
        onBackPressed();
        return true;
    }
    return super.onOptionsItemSelected(item);
}
```

### 4. Logout Navigation
```java
Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
startActivity(intent);
finish();
```

## Data Passing Between Activities

### Sending Data
```java
intent.putExtra("course_id", course.getId());        // int
intent.putExtra("course_name", course.getName());    // String
intent.putExtra("user_email", email);                // String
```

### Receiving Data
```java
int courseId = getIntent().getIntExtra("course_id", -1);
String courseName = getIntent().getStringExtra("course_name");
String userEmail = getIntent().getStringExtra("user_email");
```

## User Feedback Mechanisms

| Type | Usage | Example |
|---|---|---|
| **Toast** | Short messages | "Login Successful!", "Category: Programming" |
| **AlertDialog** | Confirmations, Info | Logout confirm, enrollment success, forgot password |
| **setError()** | Form field errors | Email format, empty fields |
| **ProgressBar** | Loading indication | Login loading, enrollment submission |
