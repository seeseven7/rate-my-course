package edu.vassar.cmpu203.rate_my_course.controller.model;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * This will access the assets folder containing txt files with ask banner information
 */
public class CourseLoader {
    public static String loadFromAssets(Context context) {
        StringBuilder content = new StringBuilder();
        try {
            InputStream is = context.getAssets().open("courses.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }
}