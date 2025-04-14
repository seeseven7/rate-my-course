package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentDisplaySearchBinding;

public class DisplaySearchFragment extends Fragment implements DisplaySearchUI {
    private FragmentDisplaySearchBinding binding;
    private Listener listener;
    private AutoCompleteTextView departmentSearch;
    private List<String> departments;

    // on create view for the fragment
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDisplaySearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    // on view is created for the fragment
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.courseCodeSearch.setOnEditorActionListener((v, actionId, event) -> {
            performCourseCodeSearch();
            return true;
        });

        binding.departmentSearch.setOnEditorActionListener((v, actionId, event) -> {
            performDepartmentSearch();
            return true;
        });
    }

    private void performCourseCodeSearch() {
        String query = binding.courseCodeSearch.getText().toString().trim();
        if (query.isEmpty()) {
            displayError("Please enter a course code");
        } else {
            listener.onSearchByCourseCode(query);
        }
    }

    private void performDepartmentSearch() {
        String query = binding.departmentSearch.getText().toString().trim();
        if (query.isEmpty()) {
            displayError("Please enter a department");
        } else {
            listener.onSearchByDepartment(query.toUpperCase());
        }
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Override
    public void displaySearchResults(List<Course> results) {
        if (results.isEmpty()) {
            displayError("No courses found");
        } else {
            // For now, just show first result - we'll implement proper listing later
            Course course = results.get(0);
            ((Controller)requireActivity()).navigateToCourseDetails(course);
        }
    }

    @Override
    public void displayError(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
    }

    // temporary, doesnt work rn
    public void onCourseClickedExample(Course course) {
        listener.onCourseClickedExample(course);
    }

}