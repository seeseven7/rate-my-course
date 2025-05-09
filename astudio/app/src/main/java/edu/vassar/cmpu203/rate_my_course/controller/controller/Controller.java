package edu.vassar.cmpu203.rate_my_course.controller.controller;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.CourseRegister;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;
import edu.vassar.cmpu203.rate_my_course.controller.persistence.FirestoreFacade;
import edu.vassar.cmpu203.rate_my_course.controller.persistence.PersistenceFacade;
import edu.vassar.cmpu203.rate_my_course.controller.view.AddReviewFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.AddReviewUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.AuthFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.AuthUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayCourseFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayCourseUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplaySearchFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplaySearchUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.MainUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.NgpFragFactory;
import edu.vassar.cmpu203.rate_my_course.controller.view.ViewUserProfileFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.ViewUserProfileUI;

public class Controller extends AppCompatActivity implements AuthUI.Listener, DisplaySearchUI.Listener, DisplayCourseUI.Listener, AddReviewUI.Listener, ViewUserProfileUI.Listener {

    public MainUI mainUI;
    private CourseRegister courses = new CourseRegister();
    private Course currCourse;
    private PersistenceFacade persistenceFacade; // data persistence delegate
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private String userID;
    private User currUser = new User(); // keeps track of who the currently logged-on user is

    User user1 = new User("Teacher'sPet", "alpaca", "Vassar");
    User user2 = new User("SleepySloth", "wonder!", "Vassar");
    User user3 = new User("Wildcard", "violence!", "Vassar");
    User user4 = new User("Optimist69", "reggae_rocks!", "Vassar");
    User user5 = new User("PeanutButter", "jelly_time", "Vassar");
    User user6 = new User("Frankenstein", "is_alive!", "Vassar");
    User defaultUser = new User("DefaultUser", "password", "Vassar");

    // initializes first screen when opening app
    protected void onCreate(Bundle savedInstanceState) {
        // custom frag
        this.getSupportFragmentManager().setFragmentFactory(new NgpFragFactory(this));
        super.onCreate(savedInstanceState);

//        // load courses from file
//        String rawData = CourseLoader.loadFromAssets(this);
//        List<Course> parsedCourses = CourseParser.parse(rawData);
//
//        // add to course register
//        for (Course course : parsedCourses) {
//            courses.addCourse(course.getKey(), course);
//        }

        this.mainUI = new MainUI(this);

        DisplaySearchFragment fragment = new DisplaySearchFragment();
        fragment.setListener(this);
        mainUI.displayFragment(fragment);

        setContentView(this.mainUI.getRootView());

        this.persistenceFacade = new FirestoreFacade(); // init persistence facade

        if (savedInstanceState == null) { // indicates first activity launch
            this.onAuth();
        }

//        Map<String, Object> user1Map = new HashMap<>();
//        user1Map.put("username", "thissucks!");
//        user1Map.put("password", "why!!!");
//        user1Map.put("school", "Vassar");
//
//        CollectionReference userRef = db.collection("users");
//        DocumentReference docref = userRef.document();
//        String docid = docref.getId();
//        userID = docid;
//
//        Log.i("rate_my_course", docid);
//        docref.set(user1Map, SetOptions.merge()).addOnSuccessListener(new OnSuccessListener<Void>() {
//                    @Override
//                    public void onSuccess(@NonNull Void avoid) {
//                        Log.d("rate_my_course", "User updated successfully");
//                    }
//                })
//                .addOnFailureListener(new OnFailureListener() {
//                    @Override
//                    public void onFailure(@NonNull Exception e) {
//                        Log.w("rate_my_course", "Error updating user", e);
//                    }
//                });

    }


//    private String loadCourseData() {
//        StringBuilder sb = new StringBuilder();
//        try (InputStream is = getAssets().open("courses.txt");
//             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
//            String line;
//            while ((line = br.readLine()) != null) {
//                sb.append(line).append("\n");
//            }
//        } catch (IOException e) {
//            Log.e("Controller", "Error loading course data", e);
//        }
//        return sb.toString();
//    }

    public Controller() {

        // sample courses with reviews
        Course cmpu240 = new Course("CMPU", "240-51", "Theory of Computation", "MWF", "10:30-11:45", "Luke Hunsberger");
        cmpu240.addReview("Teacher'sPet", "Challenging but rewarding", 9, "The automata theory section was tough but eye-opening.", List.of("theoretical", "proof-heavy"));
        cmpu240.addReview("SleepySloth","Great professor", 8, "Dr. Hunsberger makes complex topics approachable.", List.of("engaging", "clear-lectures"));

        Course cmpu24052 = new Course("CMPU", "240-52", "Theory of Computation", "MWF", "9:00-10:15", "Thomas Wood");
        cmpu24052.addReview("Wildcard","He does not know how to teach!", 3, "The tests were very convoluted and the lectures were incredibly confusing. I learned more from the textbook then I did from the class.", List.of("theoretical", "proof-heavy", "textbook", "bad tests"));
        cmpu24052.addReview("SleepySloth","Nice Professor", 6, "The teacher is very nice and is always willing to help students in office hours. He clearly has a passion for the subject, but the lectures are a bit boring.", List.of("office hours necessary", "disconnected lectures"));

        Course cmpu20351 = new Course("CMPU", "203-51", "Software Design", "MWF", "10:30-11:45", "Rui Meireles");
        cmpu20351.addReview("Teacher'sPet","A lot of work but transformational", 9, "Learned so much about Java development you have no idea", List.of("hands-on", "awesomesauce"));
        cmpu20351.addReview("Optimist69","Great professor", 8, "Prof. Meireles makes complex topics approachable.", List.of("engaging", "clear-lectures"));

        Course cmpu20352 = new Course("CMPU", "203-52", "Software Design", "MWF", "12:00-13:15", "Rui Meireles");
        cmpu20352.addReview("Evil One","Ye", 9, "Awesomesauce", List.of("hands-on"));

        // empty course page to test out having no reviews
        Course cmpu20353 = new Course("CMPU", "203-53", "Software Design", "MWF", "19:00-20:15", "Rui Meireles");

        Course cmpu24151 = new Course("CMPU", "241-51", "Analysis of Algorithms", "MWF", "9:00-10:15", "Someone Else");
        cmpu24151.addReview("SleepySloth","He does not know how to teach!", 3, "The tests were very convoluted and the lectures were incredibly confusing. I learned more from the textbook then I did from the class.", List.of("theoretical", "proof-heavy", "textbook", "bad tests"));
        cmpu24151.addReview("Wildcard","Nice Professor", 6, "The teacher is very nice and is always willing to help students in office hours. He clearly has a passion for the subject, but the lectures are a bit boring.", List.of("office hours necessary", "disconnected lectures"));

        Course cmpu10151 = new Course("CMPU", "101-51", "Intro to Computer Science", "MWF", "9:00-10:15", "Marc Smith");
        cmpu10151.addReview("PeanutButter","Changed my life", 9, "I didn't know Computer Science could be so fun!", List.of("theoretical", "proofs", "easy tests"));
        cmpu10151.addReview("Wildcard","Too hard", 6, "Yeah I took this for my quantitative req and I really can't get python", List.of("not-a-cs-major", "wrong-place"));

        Course art106 = new Course("ART", "106-51", "Introduction to Art History", "MWF", "12:00-12:50", "Brian Lukacher");
        art106.addReview("SleepySloth","Fantastic overview", 10, "Loved the Rococo art deep dive!", List.of("visual-learning", "historical"));
        art106.addReview("Frankenstein","Too much reading", 5, "Interesting content but workload was heavy.", List.of("reading-intensive", "time-consuming"));

        this.courses.addCourse(cmpu10151.getKey(), cmpu10151);
        this.courses.addCourse(cmpu20351.getKey(), cmpu20351);
        this.courses.addCourse(cmpu20352.getKey(), cmpu20352);
        this.courses.addCourse(cmpu20353.getKey(), cmpu20353);
        this.courses.addCourse(cmpu240.getKey(), cmpu240);
        this.courses.addCourse(cmpu24052.getKey(), cmpu24052);
        this.courses.addCourse(cmpu24151.getKey(), cmpu24151);
        this.courses.addCourse(art106.getKey(), art106);
    }


    /**
     * Adds a new review to the current course and delegates review creation to addReview
     */
    @Override
    public void onAddReview(String header, int score, String message, List<String> tags, AddReviewUI ui) {
        if (currCourse != null) {
            String author = currUser.getUsername();

            Review review = currCourse.addReview(author, header, score, message, tags);
            currUser.addUserReview(currCourse, review);

            Map<String, Object> newReview = new HashMap<>();
            newReview.put("Course", currCourse.getKey());
            newReview.put("Author", author);
            newReview.put("Header", header);
            newReview.put("Score", score);
            newReview.put("Message", message);
            newReview.put("Tags", tags);

            CollectionReference arRef = db.collection("reviews");
            DocumentReference courseRef = db.collection("courses").document(currCourse.getKey());
            DocumentReference urRef = db.collection("users").document(userID);


            DocumentReference docref = arRef.document();
            String docid = docref.getId();
            Log.i("rate_my_course", docid);
            docref.set(newReview, SetOptions.merge()).addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(@NonNull Void avoid) {
                            Log.d("rate_my_course", "User updated successfully");
                            onGoBackFromAddReview();
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Log.w("rate_my_course", "Error updating user", e);
                        }
                    });

            courseRef
                    .update("reviews", newReview)
                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void aVoid) {
                            Log.d("rate_my_course", "Course reviews successfully updated!");
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Log.w("rate_my_course", "Error updating document", e);
                        }
                    });
            urRef
                    .update("user_reviews", newReview)
                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void aVoid) {
                            Log.d("rate_my_course", "User reviews successfully updated!");
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Log.w("rate_my_course", "Error updating document", e);
                        }
                    });
        }
    }

    /**
     * Helper method that displays the auth fragment.
     */
    private void onAuth() {
        AuthFragment afrag = new AuthFragment();
        afrag.setListener(this);
        this.mainUI.displayFragment(afrag);
    }

    /* AuthUI.Listener implementation start */
    /**
     * Called to indicate the user's desire to register an account.
     *
     * @param school the user-provided school.
     * @param username the user-provided username.
     * @param password the user-provided password.
     * @param ui the generator of the event.
     */
    @Override
    public void onRegister(String school, String username, String password, AuthUI ui) {
        User user = new User(school, username, password);
        this.persistenceFacade.createUserIfNotExists(user, new PersistenceFacade.BinaryResultListener() {
            @Override
            public void onYesResult(String docID) { // successfully registered
                userID = docID;
                ui.onRegisterSuccess();
            }

            @Override
            public void onNoResult() { // user with specified username already exists
                ui.onUserAlreadyExists();
            }
        });
    }

    /**
     * Called to indicate the user's desire to sign onto the system.
     *
     * @param school the user-provided school.
     * @param username the user-provided username.
     * @param password the user-provided password.
     * @param ui the generator of the event.
     */
    @Override
    public void onSigninAttempt(String school, String username, String password, AuthUI ui) {
        this.persistenceFacade.retrieveUser(username, new PersistenceFacade.DataListener<User>() {
            @Override
            public void onDataReceived(String docID, @NonNull User user) { // user exists
                userID = docID;
                if (user.validatePassword(password) && user.validateSchool(school)){ // is the password correct?
                    Controller.this.currUser = user;
                    Controller.this.onReturn();
                } else ui.onInvalidCredentials(); // incorrect password
            }

            @Override
            public void onNoDataFound() { // user doesn't exist
                ui.onInvalidCredentials();
            }
        });
    }
    /* AuthUI.Listener implementation end */

    /**
     * Creates new AddReviewFragment, sets the listener, and displays the fragment
     */
    @Override
    public void onCreateReview() {
        AddReviewFragment arfrag = new AddReviewFragment();
        arfrag.setListener(this);
        this.mainUI.displayFragment(arfrag);
    }

    /**
     * Returns to DisplayCourseFragment from the AddReviewFragment
     */
    @Override
    public void onGoBackFromAddReview() {
        DisplayCourseFragment drfrag = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", this.currCourse);
        drfrag.setArguments(args);
        drfrag.setListener(this);
        this.mainUI.displayFragment(drfrag);
    }

    /**
     * Returns to DisplaySearchFragment
     */
    @Override
    public void returnToSearch() {
        DisplaySearchFragment fragment = new DisplaySearchFragment();
        fragment.setListener(this);
        mainUI.displayFragment(fragment);
    }

    /**
     * Calls the returnToSearch() method
     */
    @Override
    public void onReturn(){
        returnToSearch();
    }


    /**
     *  Handles exact code searches, taking in the courseCode and finding its course if it exists
     */
    @Override
    public void onSearchByCourseCode(String courseCode) {
        // normalize input
        String normalizedCode = courseCode.trim().toUpperCase();

        // check if course exists
        Course course = courses.getCourse(normalizedCode);
        if (course != null) {
            navigateToCourseDetails(course);
        } else {
            // safely show error in fragment
            runOnUiThread(() -> {
                Fragment current = this.mainUI.getCurrentFragment();
                if (current instanceof DisplaySearchUI) {
                    ((DisplaySearchUI) current).displayError("Course not found: " + normalizedCode);
                }
            });
        }
    }

    /**
     * Handles department searches, taking in the department and helping to populate display with courses in the department
     */
    @Override
    public void onSearchByDepartment(String department) {
        List results = courses.getDeptCourse(department);
        ((DisplaySearchFragment) this.mainUI.getCurrentFragment()).displaySearchResults(results);
    }

    /**
     * handles middle ground, taking in the department and a number and helps populate the display
     */
    @Override
    public void onSearchByDepartmentAndNumber(String deptAndNumber) {
        try {
            String[] parts = deptAndNumber.split("-");
            String dept = parts[0];
            String number = parts[1];

            List results = courses.getDeptNumCourse(dept, number);

            runOnUiThread(() -> {
                Fragment current = this.mainUI.getCurrentFragment();
                if (current instanceof DisplaySearchUI) {
                    ((DisplaySearchUI) current).displaySearchResults(results);
                }
            });
        } catch (Exception e) {
            runOnUiThread(() -> {
                Fragment current = this.mainUI.getCurrentFragment();
                if (current instanceof DisplaySearchUI) {
                    ((DisplaySearchUI) current).displayError("Invalid department/number format");
                }
            });
        }
    }

    /**
     * Recieves a course selection from search results and creates DisplayCourseFragment and populates course page information
     * @param course
     */
    @Override
    public void onCourseClickedExample(Course course) {
        this.currCourse = course;
        DisplayCourseFragment fragment = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", course);
        fragment.setArguments(args);
        fragment.setListener(this);
        mainUI.displayFragment(fragment);
    }

    /**
     * Creates the ViewUserProfileFragment and navigates to the fragment display, populating the information
     */
    @Override
    public void onUserProfileClicked(){
        ViewUserProfileFragment userfrag = new ViewUserProfileFragment();

        Bundle args = new Bundle();
        args.putString("username", currUser.getUsername());
        args.putString("password", currUser.getPassword());
        args.putString("school", currUser.getSchool());
        userfrag.setArguments(args);

        userfrag.setListener(this);
        this.mainUI.displayFragment(userfrag);
    }

    /**
     * Handles instructor searches, taking in the instructor name and helping to populate display with their courses
     */
    @Override
    public void onSearchByInstructor(String instructorQuery) {
        List<Course> results = courses.getCoursesByInstructor(instructorQuery);
        runOnUiThread(() -> {
            Fragment current = this.mainUI.getCurrentFragment();
            if (current instanceof DisplaySearchUI) {
                ((DisplaySearchUI) current).displaySearchResults(results);
            }
        });
    }

    /**
     * Helper method for transitioning to the course Page, acting as handles navigation
     * @param course contains the course information for the display
     */
    private void navigateToCourseDetails(Course course) {
        this.currCourse = course;
        // extract department and course number (ignore section)
        String department = course.department;
        String courseNumber = course.courseCode.split("-")[0];
        String instructor = course.getInstructor();
        // aggregate reviews from all courses with same department, course number, and instructor
        // WIP; not working for some reason
        List<Review> allReviews = new ArrayList<>();
        for (Course c : courses.getCoursesByInstructor(instructor)) {
            if (c.department.equals(department) && c.courseCode.startsWith(courseNumber + "-")) {
                allReviews.addAll(c.getReviews());
            }
        }
        // create a copy of the course to display, but with all reviews
        Course displayCourse = new Course(course.department, course.courseCode, course.title, course.days, course.time, course.instructor);
        displayCourse.reviews = allReviews;
        displayCourse.setAvgScore();
        DisplayCourseFragment fragment = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", displayCourse);
        fragment.setArguments(args);
        fragment.setListener(this);
        mainUI.displayFragment(fragment);
    }

    /**
     * Finds the review in the course and updates it
     * @param course the course being entered
     * @param review the updated review
     */
    public void updateReview(Course course, Review review) {
        // find and update the review in the course
        for (Review r : course.getReviews()) {
            if (r.equals(review)) {
                r.likes = review.likes;
                r.flagged = review.flagged;
                r.likedByUsers = review.likedByUsers;
                break;
            }
        }
    }

    /**
     * Retrieves the UserReviews for the designated user with the username
     * @param username of the user
     * @return the UserReviews
     */
    @Override
    public Map<Course, Review> onGetUserReviews(String username) {
        return courses.getUserReviews(username);
//        return currUser.getUserReviews();
    }
    public void onChangeUsername(String username, ViewUserProfileUI ui){

    }

}