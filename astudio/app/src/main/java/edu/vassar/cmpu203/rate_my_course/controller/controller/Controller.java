package edu.vassar.cmpu203.rate_my_course.controller.controller;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.SetOptions;
import com.google.firebase.firestore.Source;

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

    private static final String CUR_REVIEW  = "currReview";
    private static final String CUR_STATE = "currState";
    private static final String CUR_USER = "currUser";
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

        // DO NOT DELETE! The command to run the parser, loader, and uploader for course population
        // edu.vassar.cmpu203.rate_my_course.controller.model.CourseUploader.uploadCoursesFromAssets(this);

        this.mainUI = new MainUI(this);

        DisplaySearchFragment fragment = new DisplaySearchFragment();
        fragment.setListener(this);
        mainUI.displayFragment(fragment);

        setContentView(this.mainUI.getRootView());

        this.persistenceFacade = new FirestoreFacade(); // init persistence facade

        // load CourseRegister with deferred processing
        this.persistenceFacade.loadCourseRegister(new PersistenceFacade.DataListener<CourseRegister>() {
            @Override
            public void onDataReceived(String id, @NonNull CourseRegister ledger) {
                Log.i("rate_my_course", "CourseRegister received by controller");
                Controller.this.courses = ledger;
            }

            @Override
            public void onNoDataFound() {}
        });

        if (savedInstanceState == null) { // indicates first activity launch
            this.onAuth();
        }


    }

    /**
     * Called before activity destruction to give it an opportunity to store state to help future
     * reconstruction.
     *
     * @param

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(CUR_STATE, this.curState.name());
        outState.putSerializable(CUR_SALE, this.curSale);
        outState.putSerializable(CUR_USER, this.curUser);
    }
    */

    /**
     * Adds a new review to the current course and delegates review creation to addReview
     */
    @Override
    public void onAddReview(String header, int score, String message, List<String> tags, AddReviewUI ui) {
        if (currCourse != null) {
            String author = currUser.getUsername();
            // Extract shared key components
            String department = currCourse.department;
            String courseNum = currCourse.courseCode.split("-")[0];
            String instructor = currCourse.instructor;
            // Get all sections with same instructor and course code
            List<Course> sharedCourses = courses.getCoursesBySharedKey(department, courseNum, instructor);
            for (Course course : sharedCourses) {
                Review review = course.addReview(author, header, score, message, tags);
                currUser.addUserReview(course, review);
                this.persistenceFacade.saveReview(currUser, course, review);
            }
            onGoBackFromAddReview();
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
                    Map<Course, Review> userReviews = courses.convertToUserReviews(user.getStringUserReviews());
                    user.setUserReviews(userReviews);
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
        DisplayCourseFragment drfrag = new DisplayCourseFragment(this.currCourse);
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
        DisplayCourseFragment fragment = new DisplayCourseFragment(this.currCourse);
        fragment.setListener(this);
        mainUI.displayFragment(fragment);
    }

    /**
     * Creates the ViewUserProfileFragment and navigates to the fragment display, populating the information
     */
    @Override
    public void onUserProfileClicked(){
        ViewUserProfileFragment userfrag = new ViewUserProfileFragment(currUser);

        Bundle args = new Bundle();
        args.putString("username", currUser.getUsername());
        args.putString("password", currUser.getAuthKey());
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
        List<Course> sharedCourses = courses.getCoursesBySharedKey(department, courseNumber, instructor);
        List<Review> allReviews = new ArrayList<>();
        for (Course c : sharedCourses) {
            allReviews.addAll(c.getReviews());
        }
        // create a copy of the course to display, but with all reviews
        Course displayCourse = new Course(course.department, course.courseCode, course.title, course.days, course.time, course.instructor);
        displayCourse.reviews = allReviews;
        displayCourse.setAvgScore();
        DisplayCourseFragment fragment = new DisplayCourseFragment(this.currCourse);
        Bundle args = new Bundle();
        args.putSerializable("course", displayCourse);
        fragment.setArguments(args);
        fragment.setListener(this);
        mainUI.displayFragment(fragment);
    }

//    /**
//     * Finds the review in the course and updates it
//     * @param course the course being entered
//     * @param review the updated review
//     */
//    public void updateReview(Course course, Review review) {
//        // find and update the review in the course
//        for (Review r : course.getReviews()) {
//            if (r.equals(review)) {
//                r.likes = review.likes;
//                r.flagged = review.flagged;
//                r.likedByUsers = review.likedByUsers;Map<Course, Review> onGetUserReviews(String username);
//                break;
//            }
//        }
//    }


    public void onChangeUsername(String username, ViewUserProfileUI ui){
        currUser.setUsername(username);
        this.persistenceFacade.onUpdateUser(userID, currUser);
        ui.updateUserDisplay(this.currUser);
    }

    public void onChangePassword(String password, ViewUserProfileUI ui){
        currUser.setAuthKey(password);
        this.persistenceFacade.onUpdateUser(userID, currUser);
        ui.updateUserDisplay(this.currUser);
    }

    public void onChangeSchool(String school, ViewUserProfileUI ui){
        currUser.setSchool(school);
        this.persistenceFacade.onUpdateUser(userID, currUser);
        ui.updateUserDisplay(this.currUser);
    }

    /**
     * Called when the user wants to delete an item from the sale.
     *
     * @param review the position of the element to be deleted, within the sale's line items.
     * @param ui the view that generated this notification.
     */
    @Override
    public void onDeleteReview(Review review, ViewUserProfileUI ui) {
        String courseid = this.currUser.getUserReviewId(review);
        Course course = courses.getCourseFromID(courseid);
        course.deleteCourseReview(review);

        this.currUser.deleteUserReview(review);


        this.persistenceFacade.deleteReview(currUser, course, review);
        ui.updateUserDisplay(this.currUser);
    }

}