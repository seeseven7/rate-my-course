package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.Serializable;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentDisplayCourseBinding;

public class DisplayCourseFragment extends Fragment {
    private FragmentDisplayCourseBinding binding;
    private Course course;

    public static DisplayCourseFragment newInstance(Course course) {
        DisplayCourseFragment fragment = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", (Serializable) course);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDisplayCourseBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        course = (Course) getArguments().getSerializable("course");

        binding.courseName.setText(course.getTitle());
        binding.courseCode.setText(course.getKey());
        binding.professorName.setText(course.getInstructor());
        binding.avgScore.setText(String.format("Avg: %.1f/10", course.getAvgScore()));
    }
}