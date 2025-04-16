package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentDisplaySearchBinding;

// implements DisplaySearchUI using an Android fragment
public class DisplaySearchFragment extends Fragment implements DisplaySearchUI {
    private FragmentDisplaySearchBinding binding;
    private Listener listener;
    private final SearchResultsAdapter searchResultsAdapter = new SearchResultsAdapter(new ArrayList<>());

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

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                if (query.length() >= 3) { // Only search after 3+ characters
                    performSmartSearch();
                } else {
                    // Clear results when query is too short
                    binding.searchResultsRecyclerView.setVisibility(View.GONE);
                }
            }
        });
    }

    // sets the listener object to be notified of events of interest originating in the user interface
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    // checks to see progress of search
    private void performSmartSearch() {
        String query = binding.courseCodeSearch.getText().toString().trim().toUpperCase();

        if (query.isEmpty()) {
            binding.searchResultsRecyclerView.setVisibility(View.GONE);
            return;
        }

        // clear previous results
        binding.searchResultsRecyclerView.setVisibility(View.VISIBLE);

        if (query.matches("[A-Z]+-\\d+-\\d+")) { // Full course code
            listener.onSearchByCourseCode(query);
        }
        else if (query.matches("[A-Z]+-\\d+")) { // Department + number
            listener.onSearchByDepartmentAndNumber(query);
        }
        else if (query.matches("[A-Z]+")) { // Department only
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

        public SearchResultsAdapter(List<Course> courses) {
            this.courses = courses;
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
            }

            public void bind(Course course) {
                courseCodeText.setText(course.getKey());
                courseTitleText.setText(course.getTitle());
                instructorText.setText(course.getInstructor());
            }
        }
    }

    // display the results of the search
    @Override
    public void displaySearchResults(List<Course> results) {
        if (results == null || results.isEmpty()) {
            binding.searchResultsRecyclerView.setVisibility(View.GONE);
            // only show error if there was actually a search
            if (!binding.courseCodeSearch.getText().toString().trim().isEmpty()) {
                displayError("No courses found matching your search");
            }
        } else {
            SearchResultsAdapter adapter = new SearchResultsAdapter(results);
            adapter.setOnCourseClickListener(course -> listener.onCourseClickedExample(course));
            binding.searchResultsRecyclerView.setAdapter(adapter);
            binding.searchResultsRecyclerView.setVisibility(View.VISIBLE);
        }
    }

    // self-explanatory lol
    @Override
    public void displayError(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT).show();
    }

}