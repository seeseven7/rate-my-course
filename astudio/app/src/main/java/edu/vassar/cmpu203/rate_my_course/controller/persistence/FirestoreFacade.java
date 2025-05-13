package edu.vassar.cmpu203.rate_my_course.controller.persistence;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.SetOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.CourseRegister;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;

/**
 * Class that implements the persistence facade by saving/loading data to/from a Google Cloud
 * Firestore database.
 */
public class FirestoreFacade implements PersistenceFacade {

    private static final String USER_COLLECTION = "users";
    private final CollectionReference usersCref = FirebaseFirestore.getInstance().collection(USER_COLLECTION);
    private static final String COURSE_REGISTER_COLLECTION = "course-register";
    private final CollectionReference courseRegisterCref = FirebaseFirestore.getInstance().collection(COURSE_REGISTER_COLLECTION);
    private final CollectionReference coursesColl = courseRegisterCref.document("vassar-register").collection("courses");
    private static final String COURSES_COLLECTION = "courses";
    private final CollectionReference courses = FirebaseFirestore.getInstance().collection(COURSES_COLLECTION);
    private static final String REVIEWS_COLLECTION = "reviews";
    private final CollectionReference reviews = FirebaseFirestore.getInstance().collection(REVIEWS_COLLECTION);

    private String userID = "";


    /**
     * Saves new sale to underlying persistence subsystem.
     *
     * @param review the sale object to be saved.
     */
    @Override
    public void saveReview(User user, Course currCourse, @NonNull final Review review){
        DocumentReference docref = reviews.document();
        String docid = docref.getId();
        Log.i("rate_my_course", docid);
        docref.set(review.toMap(), SetOptions.merge()).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(@NonNull Void avoid) {
                        Log.d("rate_my_course", "Reviews updated successfully");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("rate_my_course", "Error updating reviews", e);
                    }
                });

        DocumentReference courseRef = courses.document(currCourse.getId());
        courseRef
                .set(currCourse.toMap(), SetOptions.merge())
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.d("rate_my_course", "Course successfully updated!");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("rate_my_course", "Error updating course information", e);
                    }
                });

        DocumentReference urRef = usersCref.document(userID);
        urRef
                .set(user.toMap(), SetOptions.merge())
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.d("rate_my_course", "User successfully updated!");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("rate_my_course", "Error updating user information", e);
                    }
                });
    }

    /**
     * Updates users, courses, and reviews when deleting a review
     *
     * @param user
     * @param currCourse
     * @param review
     */
    // Course updated. Reviews updated. However, in course the average score is not updated again, though probably won't be a problem if multiple reviews in the course.
    // User is not updated, so still has the map in the class.
    @Override
    public void deleteReview(User user, Course currCourse, @NonNull final Review review){
        reviews.whereEqualTo("reviewId", review.getReviewId())
                .limit(1)
                .get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot qsnap) {
                        if (!qsnap.isEmpty()) {
                            DocumentSnapshot dsnap = qsnap.getDocuments().get(0);
                            DocumentReference docref = dsnap.getReference();

                            docref.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(@NonNull Void avoid) {
                                            Log.d("rate_my_course", "Review deleted successfully");
                                        }
                                    })
                                    .addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception e) {
                                            Log.w("rate_my_course", "Error deleting review", e);
                                        }
                                    });
                        }
                    }
                });

        DocumentReference courseRef = courses.document(currCourse.getId());
        courseRef
                .set(currCourse.toMap(), SetOptions.merge())
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.d("rate_my_course", "Course successfully updated!");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("rate_my_course", "Error updating course information", e);
                    }
                });

        DocumentReference urRef = usersCref.document(userID);
        urRef
                .set(user.toMap())
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.d("rate_my_course", "User successfully updated!");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("rate_my_course", "Error updating user information", e);
                    }
                });
    }

    /**
     * Issues a course register retrieval operation.
     *
     * @param listener the observer to be notified of query result.
     */
    @Override
    public void loadCourseRegister(@NonNull final DataListener<CourseRegister> listener){
        courses
                .get()
                .addOnSuccessListener(qsnap -> {
                    final CourseRegister ledger = new CourseRegister();

                    for (DocumentSnapshot courseDoc : qsnap) {
                        final Course course = Course.fromMap(Objects.requireNonNull(courseDoc.getData()));

                        ledger.addCourse(course.getId(), course);
                    }

                    Log.i("rate_my_course", "course register data read successfully");
                    String collId = courseRegisterCref.getId();
                    listener.onDataReceived(collId, ledger);

                });
    }

    /**
     *  Creates an entry for the specified User in the underlying persistence subsystem.
     *
     * @param user the user to be created
     * @param listener the observer to be notified of the query result. OnYesResult() is called if
     *                 a new user was created. Conversely, OnNoResult() is called if a user with
     *                 the specified username already existed.
     */
    @Override
    public void createUserIfNotExists(@NonNull User user, @NonNull BinaryResultListener listener) {
        this.retrieveUser(user.getUsername(),
                new DataListener<>() {
                    @Override
                    public void onDataReceived(String docID, @NonNull User user) { // username already exists
                        listener.onNoResult();
                    }

                    @Override
                    public void onNoDataFound() { // username doesn't yet exist, so create new user
                        DocumentReference userRef = usersCref.document();
                        userID = userRef.getId();
                        userRef.set(user.toMap())
                                .addOnSuccessListener(unused -> listener.onYesResult(userRef.getId()));
                    }
                });
    }

    /**
     * Retrieves the User with the specified username from the underlying persistence subsystem.
     *
     * @param username the username of the user to be retrieved.
     * @param listener observer to be notified of query result. onDataReceived() is called if a
     *                 user with the specified username was found. Otherwise, onNoDataFound() is
     *                 called.
     */
    @Override
    public void retrieveUser(@NonNull String username, @NonNull DataListener<User> listener) {
        this.usersCref.whereEqualTo("username", username)
                .limit(1)
                .get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot qsnap) {
                        if (!qsnap.isEmpty()) {
                            DocumentSnapshot dsnap = qsnap.getDocuments().get(0);
                            User user = User.fromMap(dsnap.getData());
                            userID = dsnap.getId();
                            listener.onDataReceived(dsnap.getId(), user);
                        }
                        else listener.onNoDataFound();
                    }
                });
    }

    public void onUpdateUser(String userId, @NonNull User user){
        this.usersCref.document(userId)
                .set(user.toMap(), SetOptions.merge());
    }
}
