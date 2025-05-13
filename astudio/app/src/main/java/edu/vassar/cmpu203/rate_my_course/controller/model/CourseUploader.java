package edu.vassar.cmpu203.rate_my_course.controller.model;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.CourseLoader;
import edu.vassar.cmpu203.rate_my_course.controller.model.CourseParser;

public class CourseUploader {

    /**
     * Loads course data from assets, parses it, and uploads each course to the Firestore database.
     *
     * @param context the context used to access assets
     */
    public static void uploadCoursesFromAssets(@NonNull Context context) {
        String rawData = CourseLoader.loadFromAssets(context);
        List<Course> courses = CourseParser.parse(rawData);

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        for (Course course : courses) {
            Map<String, Object> courseMap = course.toMap();
            String docId = course.getId(); // or getKey() to ignore instructor
            db.collection("courses")
                .document(docId)
                .set(courseMap)
                .addOnSuccessListener(aVoid -> Log.d("CourseUploader", "Uploaded: " + docId))
                .addOnFailureListener(e -> Log.e("CourseUploader", "Failed: " + docId, e));
        }
    }
}