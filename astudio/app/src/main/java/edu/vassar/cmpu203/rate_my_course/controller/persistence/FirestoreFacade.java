package edu.vassar.cmpu203.rate_my_course.controller.persistence;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import edu.vassar.cmpu203.rate_my_course.controller.model.CourseRegister;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;

/**
 * Class that implements the persistence facade by saving/loading data to/from a Google Cloud
 * Firestore database.
 */
public class FirestoreFacade implements PersistenceFacade {

    private static final String User_COLLECTION = "users";
    private final CollectionReference usersCref = FirebaseFirestore.getInstance().collection(User_COLLECTION);

    /**
     * Saves new sale to underlying persistence subsystem.
     *
     * @param review the sale object to be saved.
     */
    @Override
    public void saveReview(@NonNull final Review review){

    }

    /**
     * Issues a ledger retrieval operation.
     *
     * @param listener the observer to be notified of query result.
     */
    @Override
    public void loadCourseRegister(@NonNull final DataListener<CourseRegister> listener){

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
                            listener.onDataReceived(dsnap.getId(), user);
                        }
                        else listener.onNoDataFound();
                    }
                });
    }
}
