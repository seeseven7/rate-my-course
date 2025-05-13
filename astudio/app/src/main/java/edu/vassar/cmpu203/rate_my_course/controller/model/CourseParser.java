package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Will translate the information recieved from CourseLoader into course information that the app can understand
 */
public class CourseParser {
    private static final Pattern COURSE_LINE_PATTERN = Pattern.compile(
            "^([A-Z]+-\\d+-\\d+)\\s{2,}(.+?)\\s{2,}\\d\\.\\d.*?" +
                    "(MWF?|TR|M|T|W|R|F|MTWR?|MW|MR|WR|TBA)\\s{2,}" +
                    "(\\d{4}[APM]+-\\d{4}[APM]+|TBA)\\s{2,}" +
                    ".+?\\s{2,}([A-Za-z ,]+)\\s+\\d+$"
    );

    /**
     * Parses the input string into a list of Course objects.
     *
     * @param input the input string containing course information
     * @return a list of Course objects parsed from the input
     */
    public static List<Course> parse(String input) {
        List<Course> courses = new ArrayList<>();
        String[] lines = input.split("\\r?\\n");

        for (String line : lines) {
            // skip header lines and HTML tags
            if (line.trim().isEmpty() ||
                    line.contains("<div") ||
                    line.contains("COURSE ID")) continue;

            // remove HTML tags
            String cleanLine = line.replaceAll("<[^>]+>", "").trim();

            Matcher matcher = COURSE_LINE_PATTERN.matcher(cleanLine);
            if (matcher.find()) {
                String courseId = matcher.group(1);
                String title = matcher.group(2).trim();
                String days = matcher.group(3);
                String time = matcher.group(4);
                String instructor = formatName(matcher.group(5).trim());

                // extract department/number/section from course ID
                // this will post number/section split
                String[] parts = courseId.split("-");
                String department = parts[0];
                String number = parts[1];
                String section = parts[2];

                Course course = new Course(
                        department,
                        number + "-" + section,
                        title,
                        days,
                        time,
                        instructor
                );

                courses.add(course);
            }
        }
        return courses;
    }

    /**
     * Formats a name from "Last, First" to "First Last" if applicable.
     *
     * @param name the name string to format
     * @return the formatted name
     */
    private static String formatName(String name) {
        // Convert "Last, First" to "First Last"
        if (name.contains(",")) {
            String[] parts = name.split(",\\s*");
            return parts[1] + " " + parts[0];
        }
        return name;
    }
}