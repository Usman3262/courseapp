# CourseApp - Complete Widget List (STEP 10)

## 50+ Android UI Components/Widgets Used

Below is a comprehensive list of every widget used in the CourseApp, with 3-5 key properties each.

---

### 1. TextView
| Property | Value |
|---|---|
| **Used In** | All 7 Activities |
| **Purpose** | Display text (labels, titles, descriptions, values) |
| **Key Properties** | `android:text`, `android:textSize`, `android:textColor`, `android:textStyle`, `android:gravity` |
| **Example** | Course names, labels, descriptions, stats |

### 2. EditText
| Property | Value |
|---|---|
| **Used In** | LoginActivity, HomeActivity, EnrollActivity |
| **Purpose** | User text input (email, password, name, phone, reason) |
| **Key Properties** | `android:inputType`, `android:hint`, `android:drawableStart`, `android:background` |
| **Example** | `etEmail`, `etPassword`, `etFullName`, `etPhone`, `etReason` |

### 3. Button
| Property | Value |
|---|---|
| **Used In** | All Activities except SplashActivity |
| **Purpose** | Clickable action buttons |
| **Key Properties** | `android:text`, `android:backgroundTint`, `android:textColor`, `app:cornerRadius` |
| **Example** | Login button, Enroll Now, Submit, Reset, Logout |

### 4. ImageView
| Property | Value |
|---|---|
| **Used In** | All 7 Activities |
| **Purpose** | Display images/icons |
| **Key Properties** | `android:src`, `android:contentDescription`, `android:scaleType`, `android:tint`, `android:background` |
| **Example** | App logos, category icons, course images, avatar |

### 5. ImageButton
| Property | Value |
|---|---|
| **Used In** | LoginActivity |
| **Purpose** | Clickable image button (toggle password visibility) |
| **Key Properties** | `android:src`, `android:background`, `android:contentDescription` |
| **Example** | `ibTogglePassword` - show/hide password |

### 6. CheckBox
| Property | Value |
|---|---|
| **Used In** | LoginActivity, EnrollActivity |
| **Purpose** | Binary toggle (on/off) |
| **Key Properties** | `android:text`, `android:checked`, `android:textColor`, `android:textSize` |
| **Example** | Remember Me, Terms & Conditions, Newsletter |

### 7. Spinner
| Property | Value |
|---|---|
| **Used In** | CourseListActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Dropdown selection from list |
| **Key Properties** | `android:entries` (or ArrayAdapter), `android:background`, `getSelectedItemPosition()` |
| **Example** | Category filter, Sort options, Experience level, Language |

### 8. Switch
| Property | Value |
|---|---|
| **Used In** | ProfileActivity |
| **Purpose** | On/Off toggle with visual switch |
| **Key Properties** | `android:checked`, `setOnCheckedChangeListener`, `android:textOff`, `android:textOn` |
| **Example** | Enable Notifications, Dark Mode |

### 9. ProgressBar
| Property | Value |
|---|---|
| **Used In** | SplashActivity, LoginActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Show loading/progress indication |
| **Key Properties** | `style` (circular/horizontal), `android:indeterminateTint`, `android:visibility`, `android:progress`, `android:max` |
| **Example** | Splash loading, login progress, enrollment submission, overall progress |

### 10. ScrollView
| Property | Value |
|---|---|
| **Used In** | LoginActivity |
| **Purpose** | Vertical scrolling container |
| **Key Properties** | `android:fillViewport`, `android:scrollbars` |
| **Example** | Login form scrollable container |

### 11. HorizontalScrollView
| Property | Value |
|---|---|
| **Used In** | HomeActivity |
| **Purpose** | Horizontal scrolling container |
| **Key Properties** | `android:scrollbars` |
| **Example** | Category chips horizontal scroll |

### 12. RecyclerView
| Property | Value |
|---|---|
| **Used In** | HomeActivity, CourseListActivity |
| **Purpose** | Efficient list display with view recycling |
| **Key Properties** | `setLayoutManager()`, `setAdapter()`, `android:nestedScrollingEnabled`, `smoothScrollToPosition()` |
| **Example** | Popular courses list, all courses list |

### 13. CardView
| Property | Value |
|---|---|
| **Used In** | HomeActivity, CourseListActivity (item), CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Material Design card container with elevation |
| **Key Properties** | `app:cardCornerRadius`, `app:cardElevation`, `android:layout_margin`, `cardBackgroundColor` |
| **Example** | Course cards, form sections, profile sections |

### 14. Toolbar / MaterialToolbar
| Property | Value |
|---|---|
| **Used In** | HomeActivity, CourseListActivity, CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | App bar with title, navigation, actions |
| **Key Properties** | `app:title`, `app:titleTextColor`, `app:navigationIcon`, `app:subtitle`, `setSupportActionBar()` |
| **Example** | Top app bar on all main screens |

### 15. BottomNavigationView
| Property | Value |
|---|---|
| **Used In** | HomeActivity |
| **Purpose** | Bottom navigation bar with 3-5 destinations |
| **Key Properties** | `app:menu`, `app:itemIconTint`, `app:itemTextColor`, `setOnItemSelectedListener()` |
| **Example** | Home | Courses | Profile navigation |

### 16. Chip (Material)
| Property | Value |
|---|---|
| **Used In** | HomeActivity |
| **Purpose** | Filter/tag selection pills |
| **Key Properties** | `app:chipBackgroundColor`, `android:text`, `android:textColor`, `setOnCheckedChangeListener` |
| **Example** | Programming, Design, Business, Science, Language filters |

### 17. RatingBar
| Property | Value |
|---|---|
| **Used In** | CourseDetailActivity |
| **Purpose** | Star rating display/input |
| **Key Properties** | `android:numStars`, `android:stepSize`, `android:rating`, `android:isIndicator`, `style` |
| **Example** | Course rating display (4.8/5) |

### 18. SeekBar
| Property | Value |
|---|---|
| **Used In** | ProfileActivity |
| **Purpose** | Slider for numeric value selection |
| **Key Properties** | `android:max`, `android:progress`, `setOnSeekBarChangeListener()`, `android:progressTint`, `android:thumbTint` |
| **Example** | Learning pace selector (0-10) |

### 19. AutoCompleteTextView
| Property | Value |
|---|---|
| **Used In** | EnrollActivity |
| **Purpose** | Text input with dropdown suggestions |
| **Key Properties** | `setAdapter()`, `android:threshold`, `android:inputType`, `setError()` |
| **Example** | Course selection with auto-suggestions |

### 20. ListView
| Property | Value |
|---|---|
| **Used In** | CourseDetailActivity |
| **Purpose** | Simple list display |
| **Key Properties** | `android:divider`, `android:dividerHeight`, `setAdapter()`, `setOnItemClickListener()` |
| **Example** | Syllabus items, Requirements list |

### 21. ArrayAdapter
| Property | Value |
|---|---|
| **Used In** | CourseListActivity, CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Bridge between data and ListView/Spinner/AutoCompleteTextView |
| **Key Properties** | Constructor (context, layout, data), `setDropDownViewResource()` |
| **Example** | Spinner adapters, ListView adapters |

### 22. LinearLayout
| Property | Value |
|---|---|
| **Used In** | All 7 Activities |
| **Purpose** | Arrange children in single direction (horizontal/vertical) |
| **Key Properties** | `android:orientation`, `android:layout_weight`, `android:weightSum`, `android:gravity` |
| **Example** | Form field rows, stat rows, button rows |

### 23. RelativeLayout
| Property | Value |
|---|---|
| **Used In** | SplashActivity |
| **Purpose** | Position children relative to each other or parent |
| **Key Properties** | `android:layout_centerInParent`, `android:layout_alignParentBottom`, `android:gravity` |
| **Example** | Splash screen centered content |

### 24. ConstraintLayout
| Property | Value |
|---|---|
| **Used In** | item_course.xml (RecyclerView item) |
| **Purpose** | Flat layout with constraint-based positioning |
| **Key Properties** | `app:layout_constraintTop_toBottomOf`, `app:layout_constraintStart_toStartOf`, `android:layout_width="0dp"` (match_constraint) |
| **Example** | Course card item layout |

### 25. CoordinatorLayout
| Property | Value |
|---|---|
| **Used In** | HomeActivity, CourseListActivity, CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Enhanced FrameLayout with behavior coordination |
| **Key Properties** | `android:layout_gravity`, child behaviors, FAB coordination |
| **Example** | Main root layout with FAB and bottom nav |

### 26. NestedScrollView
| Property | Value |
|---|---|
| **Used In** | CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | ScrollView that works with nested scrolling children |
| **Key Properties** | `android:fillViewport`, works with RecyclerView inside |
| **Example** | Scrollable content area in detail/enroll/profile screens |

### 27. FloatingActionButton (FAB)
| Property | Value |
|---|---|
| **Used In** | CourseListActivity |
| **Purpose** | Circular floating action button for primary action |
| **Key Properties** | `android:src`, `app:backgroundTint`, `app:tint`, `android:layout_gravity`, `setOnClickListener()` |
| **Example** | Scroll to top button |

### 28. ProgressBar (Horizontal)
| Property | Value |
|---|---|
| **Used In** | ProfileActivity |
| **Purpose** | Horizontal progress indicator |
| **Key Properties** | `style="?android:attr/progressBarStyleHorizontal"`, `android:progress`, `android:max`, `android:progressTint` |
| **Example** | Overall learning progress (33%) |

### 29. View (as Divider)
| Property | Value |
|---|---|
| **Used In** | All Activities (multiple layouts) |
| **Purpose** | Visual separator/line |
| **Key Properties** | `android:layout_height="1dp"`, `android:background`, `android:layout_width` |
| **Example** | Horizontal dividers between sections |

### 30. View (as Overlay)
| Property | Value |
|---|---|
| **Used In** | item_course.xml |
| **Purpose** | Gradient overlay on images |
| **Key Properties** | `android:background="@drawable/bg_gradient_overlay"`, positioned over ImageView |
| **Example** | Dark gradient on course card images |

### 31. Space
| Property | Value |
|---|---|
| **Used In** | LoginActivity |
| **Purpose** | Invisible spacer for layout alignment |
| **Key Properties** | `android:layout_width="0dp"`, `android:layout_weight` |
| **Example** | Spacer between CheckBox and Forgot Password link |

### 32. AlertDialog
| Property | Value |
|---|---|
| **Used In** | LoginActivity, HomeActivity, CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Modal dialog with title, message, buttons |
| **Key Properties** | `setTitle()`, `setMessage()`, `setPositiveButton()`, `setNegativeButton()`, `setIcon()`, `show()` |
| **Example** | Logout confirmation, enrollment success, forgot password |

### 33. Toast
| Property | Value |
|---|---|
| **Used In** | All Activities |
| **Purpose** | Brief popup message |
| **Key Properties** | `makeText(context, message, duration)`, `show()`, `LENGTH_SHORT`, `LENGTH_LONG` |
| **Example** | "Login Successful!", "Form reset successfully" |

### 34. Intent
| Property | Value |
|---|---|
| **Used In** | All Activities |
| **Purpose** | Navigate between activities and pass data |
| **Key Properties** | `putExtra()`, `getStringExtra()`, `getIntExtra()`, `addFlags()`, `startActivity()` |
| **Example** | All screen transitions |

### 35. Menu (XML)
| Property | Value |
|---|---|
| **Used In** | HomeActivity (bottom nav) |
| **Purpose** | Define menu items for BottomNavigationView |
| **Key Properties** | `<item android:id>`, `android:icon`, `android:title` |
| **Example** | bottom_nav_menu.xml with Home, Courses, Profile |

### 36. Drawable (Vector)
| Property | Value |
|---|---|
| **Used In** | All Activities |
| **Purpose** | Scalable vector icons |
| **Key Properties** | `android:viewportWidth`, `android:viewportHeight`, `<path>`, `android:tint` |
| **Example** | ic_home, ic_person, ic_book, ic_star, etc. |

### 37. Drawable (Shape)
| Property | Value |
|---|---|
| **Used In** | All Activities |
| **Purpose** | XML-defined shapes for backgrounds |
| **Key Properties** | `<solid>`, `<corners>`, `<stroke>`, `<gradient>` |
| **Example** | bg_card.xml, bg_button_primary.xml, bg_circle.xml |

### 38. GradientDrawable (via XML)
| Property | Value |
|---|---|
| **Used In** | SplashActivity, item_course.xml |
| **Purpose** | Gradient backgrounds |
| **Key Properties** | `android:type="linear"`, `android:angle`, `android:startColor`, `android:endColor` |
| **Example** | Splash screen gradient, image overlay gradient |

### 39. ArrayAdapter (for Spinner)
| Property | Value |
|---|---|
| **Used In** | CourseListActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Populate Spinner from string-array resource |
| **Key Properties** | `createFromResource()`, `setDropDownViewResource()`, `simple_spinner_item` |
| **Example** | Category filter, experience levels, languages |

### 40. LinearLayoutManager
| Property | Value |
|---|---|
| **Used In** | HomeActivity, CourseListActivity |
| **Purpose** | Layout manager for RecyclerView (vertical/horizontal) |
| **Key Properties** | Constructor (context), `setOrientation()`, default is vertical |
| **Example** | Vertical course list in RecyclerView |

### 41. RecyclerView.Adapter
| Property | Value |
|---|---|
| **Used In** | CourseAdapter.java |
| **Purpose** | Bind data to RecyclerView items |
| **Key Properties** | `onCreateViewHolder()`, `onBindViewHolder()`, `getItemCount()`, `notifyDataSetChanged()` |
| **Example** | CourseAdapter binding Course objects to item_course.xml |

### 42. RecyclerView.ViewHolder
| Property | Value |
|---|---|
| **Used In** | CourseAdapter.java |
| **Purpose** | Cache view references for RecyclerView items |
| **Key Properties** | `itemView.findViewById()`, holds references to all child views |
| **Example** | CourseViewHolder with ivCourseImage, tvCourseName, etc. |

### 43. Handler
| Property | Value |
|---|---|
| **Used In** | SplashActivity |
| **Purpose** | Delayed execution |
| **Key Properties** | `postDelayed(Runnable, delayMillis)` |
| **Example** | 3-second splash delay before navigating to Login |

### 44. Runnable
| Property | Value |
|---|---|
| **Used In** | SplashActivity, EnrollActivity |
| **Purpose** | Executable code block for delayed/posted execution |
| **Key Properties** | `run()` method, used with Handler or View.postDelayed |
| **Example** | Splash navigation, enrollment submission delay |

### 45. TextUtils
| Property | Value |
|---|---|
| **Used In** | LoginActivity, EnrollActivity, HomeActivity |
| **Purpose** | Text utility methods |
| **Key Properties** | `isEmpty()`, `trim()` |
| **Example** | Form validation checks |

### 46. Collections / Comparator
| Property | Value |
|---|---|
| **Used In** | CourseListActivity |
| **Purpose** | Sort lists |
| **Key Properties** | `Collections.sort(list, comparator)`, `Comparator.compare()` |
| **Example** | Sort courses by name, rating, price |

### 47. ArrayList
| Property | Value |
|---|---|
| **Used In** | CourseDataProvider, CourseListActivity, HomeActivity |
| **Purpose** | Dynamic list of Course objects |
| **Key Properties** | `add()`, `size()`, `get()`, `isEmpty()` |
| **Example** | List of all courses, filtered courses |

### 48. List
| Property | Value |
|---|---|
| **Used In** | CourseDataProvider, CourseAdapter |
| **Purpose** | Interface for ordered collections |
| **Key Properties** | Used as parameter type in adapter and data provider |
| **Example** | `List<Course>` in CourseAdapter constructor |

### 49. DialogInterface
| Property | Value |
|---|---|
| **Used In** | LoginActivity, HomeActivity, CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Handle dialog button clicks |
| **Key Properties** | `onClick(DialogInterface, int which)`, `which` = BUTTON_POSITIVE/NEGATIVE |
| **Example** | AlertDialog button callbacks |

### 50. Resources (getString, getColor)
| Property | Value |
|---|---|
| **Used In** | All Activities |
| **Purpose** | Access string/color resources programmatically |
| **Key Properties** | `getString(R.string.xxx)`, `getResources().getColor(R.color.xxx)` |
| **Example** | Setting dynamic colors, accessing string resources |

### 51. Bundle
| Property | Value |
|---|---|
| **Used In** | All Activities (onCreate) |
| **Purpose** | Pass state during activity lifecycle |
| **Key Properties** | `onCreate(Bundle savedInstanceState)` |
| **Example** | Activity state restoration |

### 52. MenuItem
| Property | Value |
|---|---|
| **Used In** | CourseListActivity, CourseDetailActivity, EnrollActivity, ProfileActivity |
| **Purpose** | Handle toolbar menu item clicks |
| **Key Properties** | `getItemId()`, `android.R.id.home` (back button) |
| **Example** | Toolbar back button handling |

### 53. ViewGroup
| Property | Value |
|---|---|
| **Used In** | CourseAdapter (onCreateViewHolder) |
| **Purpose** | Parent container for inflated views |
| **Key Properties** | Used in `LayoutInflater.from().inflate(layout, parent, false)` |
| **Example** | RecyclerView item inflation |

### 54. LayoutInflater
| Property | Value |
|---|---|
| **Used In** | CourseAdapter |
| **Purpose** | Convert XML layout to View objects |
| **Key Properties** | `from(context).inflate(resource, root, attachToRoot)` |
| **Example** | Inflating item_course.xml in RecyclerView |

### 55. Context
| Property | Value |
|---|---|
| **Used In** | All Activities, Adapter, DataProvider |
| **Purpose** | Access app resources, start activities, show toasts |
| **Key Properties** | `startActivity()`, `getResources()`, `getSystemService()` |
| **Example** | Passed to adapter for resource access |

---

## Widget Count Summary

| Category | Count |
|---|---|
| **Input Widgets** | EditText, AutoCompleteTextView, CheckBox, Switch, Spinner, SeekBar, RatingBar, ImageButton |
| **Display Widgets** | TextView, ImageView, ProgressBar, ListView, RecyclerView |
| **Action Widgets** | Button, FloatingActionButton, Chip |
| **Layout Widgets** | LinearLayout, RelativeLayout, ConstraintLayout, CoordinatorLayout, NestedScrollView, ScrollView, HorizontalScrollView, CardView, Space, View |
| **Navigation** | Toolbar/MaterialToolbar, BottomNavigationView, Intent, Menu |
| **Dialogs/Feedback** | AlertDialog, Toast, DialogInterface |
| **Data/Utility** | ArrayAdapter, LinearLayoutManager, RecyclerView.Adapter, ViewHolder, Handler, Runnable, TextUtils, Collections, Comparator, ArrayList, List, Resources, Bundle, MenuItem, ViewGroup, LayoutInflater, Context |
| **Drawables** | Vector Drawables, Shape Drawables, Gradient Drawables |

**Total Unique Widgets/Components: 55+**
