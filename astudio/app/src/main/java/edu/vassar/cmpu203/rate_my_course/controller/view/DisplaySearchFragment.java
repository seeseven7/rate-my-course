package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.List;

import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentDisplaySearchBinding;

// implements DisplaySearchUI using an Android fragment
public class DisplaySearchFragment extends Fragment implements DisplaySearchUI {
    private FragmentDisplaySearchBinding binding;
    private Listener listener;

    // called when it's time to create the view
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

        // initialize RecyclerView once
        binding.searchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.searchResultsRecyclerView.setHasFixedSize(true);

        binding.courseCodeSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            // only called after 3 chars are inputted
            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                if (query.length() >= 3) {
                    performSmartSearch();
                } else {
                    // clear results when query is too short
                    binding.searchResultsRecyclerView.setVisibility(View.GONE);
                }
            }
        });

        this.binding.userProfileButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                listener.onUserProfileClicked();
            }
        });
    }

    // sets the listener object to be notified of events of interest originating in the user interface
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    // analyzes input and routes to correct search type
    private void performSmartSearch() {
        // sanitizes input; no more case sensitive issues and such
        String query = binding.courseCodeSearch.getText().toString().trim().toUpperCase();

        // validates input
        if (query.isEmpty()) {
            binding.searchResultsRecyclerView.setVisibility(View.GONE);
            return;
        }

        // clear previous results
        binding.searchResultsRecyclerView.setVisibility(View.VISIBLE);

        // overly-complicated implementation
        if (query.matches("[A-Z]+-\\d+-\\d+")) { // full course code
            listener.onSearchByCourseCode(query);
        }
        else if (query.matches("[A-Z]+-\\d+")) { // department + number
            listener.onSearchByDepartmentAndNumber(query);
        }
        else if (query.matches("[A-Z]+")) { // department only
            listener.onSearchByDepartment(query);
        }
        else {
            displayError("Use format: DEPT (ART), DEPT-NUM (ART-106), or DEPT-NUM-SEC (ART-106-51)");
        }
    }

    public interface OnCourseClickListener {
        void onCourseClick(Course course);
    }

    private static class SearchResultsAdapter extends RecyclerView.Adapter<SearchResultsAdapter.ViewHolder> {
        private final List<Course> courses;
        private OnCourseClickListener listener;

        // update constructor to accept listener
        public SearchResultsAdapter(List<Course> courses, OnCourseClickListener listener) {
            this.courses = courses;
            this.listener = listener;
        }

        public void setOnCourseClickListener(OnCourseClickListener listener) {
            this.listener = listener;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // inflate item layout
            View itemView = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_course_result, parent, false);
            return new ViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Course course = courses.get(position);
            holder.bind(course);
        }

        @Override
        public int getItemCount() {
            return courses.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView courseCodeText;
            private final TextView courseTitleText;
            private final TextView instructorText;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                courseCodeText = itemView.findViewById(R.id.courseCodeText);
                courseTitleText = itemView.findViewById(R.id.courseTitleText);
                instructorText = itemView.findViewById(R.id.instructorText);

                // handles course selection from search results
                itemView.setOnClickListener(v -> {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION && listener != null) {
                        listener.onCourseClick(courses.get(position));
                    }
                });
            }

            public void bind(Course course) {
                courseCodeText.setText(course.getKey());
                courseTitleText.setText(course.getTitle());
                instructorText.setText(course.getInstructor());
            }
        }
    }

    // shows results courses in recycler view
    @Override
    public void displaySearchResults(List<Course> results) {
        if (results.isEmpty()) {
            displayError("No courses found");
        } else {
            SearchResultsAdapter adapter = new SearchResultsAdapter(results, course -> {
                if (listener != null) {
                    listener.onCourseClickedExample(course);
                }
            });
            binding.searchResultsRecyclerView.setAdapter(adapter);
        }
    }

    // shows error messages during search
    @Override
    public void displayError(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT).show();
    }

}