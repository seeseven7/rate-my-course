package edu.vassar.cmpu203.rate_my_course.controller.persistence;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import edu.vassar.cmpu203.rate_my_course.controller.model.Review;

/**
 * Class that implements the persistence facade by saving/loading data to/from a Google Cloud
 * Firestore database.
 */
public class FirestoreFacade implements PersistenceFacade {

    private static final String User_COLLECTION = "users";
    private final CollectionReference userCref = FirebaseFirestore.getInstance().collection(User_COLLECTION);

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
    public void loadCourseRegister(@NonNull final Listener listener){

    }
}
