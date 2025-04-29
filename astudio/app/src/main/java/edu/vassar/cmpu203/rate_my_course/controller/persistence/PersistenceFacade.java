package edu.vassar.cmpu203.rate_my_course.controller.persistence;

import android.util.Log;

import androidx.annotation.NonNull;

import edu.vassar.cmpu203.rate_my_course.controller.model.CourseRegister;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;


public interface PersistenceFacade {
    /**
     * Interface that classes interested in being notified of data-generating events
     * from the persistence layer should implement.
     */
    interface Listener {

        /**
         * Called when the receiver has been fully loaded/received.
         *
         * @param ledger the ledger that was just received
         */
        void onCourseRegisterReceived(@NonNull CourseRegister ledger);
    }

    /**
     * Saves new sale to underlying persistence subsystem.
     *
     * @param review the sale object to be saved.
     */
    void saveReview(@NonNull final Review review);

    /**
     * Issues a ledger retrieval operation.
     *
     * @param listener the observer to be notified of query result.
     */
    void loadCourseRegister(@NonNull final Listener listener);
}
