package edu.vassar.cmpu203.rate_my_course.controller.persistence;

import android.util.Log;

import androidx.annotation.NonNull;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.CourseRegister;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;


public interface PersistenceFacade {


    /**
     * Interface that classes interested in being notified of data-generating events
     * from the persistence layer should implement.
     */
    interface DataListener<T> {

        /**
         * Called when the requested data is successfully received.
         * @param data the data that was received from the persistence subsystem.
         */
        void onDataReceived(String docID, @NonNull T data);

        /**
         * Called when the requested data isn't found in the underlying persistence subsystem.
         */
        void onNoDataFound();
    }


    /**
     * Interface that classes interested in being notified of binary (i.e., true vs false) events
     * from the persistence layer should implement.
     */
    interface BinaryResultListener {
        /**
         * Called when the answer to the issued query is positive.
         */
        void onYesResult(String userID);
        /**
         * Called when the answer to the issued query is negative.
         */
        void onNoResult();
    }

    /**
     * Saves new sale to underlying persistence subsystem.
     *
     * @param review the sale object to be saved.
     */
    void saveReview(User user, Course currCourse, @NonNull final Review review);

    /**
     * Deletes review information from underlying persistence subsytem.
     *
     * @param user is the user whose review information is being updated
     * @param currCourse is the course being updated
     * @param review is the review being deleted
     */
    void deleteReview(User user, Course currCourse, @NonNull final Review review);

    /**
     * Issues a ledger retrieval operation.
     *
     * @param listener the observer to be notified of query result.
     */
    void loadCourseRegister(@NonNull final DataListener<CourseRegister> listener);

    /**
     *  Creates an entry for the specified User in the underlying persistence subsystem.
     *
     * @param user the user to be created
     * @param listener the observer to be notified of the query result. OnYesResult() is called if
     *                 a new user was created. Conversely, OnNoResult() is called if a user with
     *                 the specified username already existed.
     */
    void createUserIfNotExists(@NonNull User user, @NonNull BinaryResultListener listener);

    /**
     * Retrieves the User with the specified username from the underlying persistence subsystem.
     *
     * @param username the username of the user to be retrieved.
     * @param listener observer to be notified of query result. onDataReceived() is called if a
     *                 user with the specified username was found. Otherwise, onNoDataFound() is
     *                 called.
     */
    void retrieveUser(@NonNull String username, @NonNull DataListener<User> listener);

    /**
     * Updates user information in underlying persistence subsystem.
     *
     * @param user the user being saved to firebase
     */
    void onUpdateUser(String userId, @NonNull final User user);
}
