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


    /**
     * Called when time to create the view
     *
     * @param inflater The LayoutInflater object that can be used to inflate
     * any views in the fragment,
     * @param container If non-null, this is the parent view that the fragment's
     * UI should be attached to.  The fragment should not add the view itself,
     * but this can be used to generate the LayoutParams of the view.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     *
     * @return
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDisplaySearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    /**
     * Initializes Recycler View and contains some query logic, as well as containing button logic
     *
     * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     */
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

        binding.courseCodeSearch.setHint("e.g. CMPU, CMPU-240-51, or Rui Meireles");
    }

    /**
     * Sets the listener object  to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    @Override
    public <L extends UI.Listener> void setListener(final L listener) {
        if (listener instanceof DisplaySearchUI.Listener) this.listener = (DisplaySearchUI.Listener) listener;
    }


    /**
     * Analyzes the input and routes to correct search type
     */
    private void performSmartSearch() {
        // sanitizes input; no more case sensitive issues and such
        String query = binding.courseCodeSearch.getText().toString().trim();
        String queryUpper = query.toUpperCase();

        // validates input
        if (query.isEmpty()) {
            binding.searchResultsRecyclerView.setVisibility(View.GONE);
            return;
        }

        // clear previous results
        binding.searchResultsRecyclerView.setVisibility(View.VISIBLE);

        // overly-complicated implementation
        if (queryUpper.matches("[A-Z]+-\\d+-\\d+")) { // full course code
            listener.onSearchByCourseCode(queryUpper);
        }
        else if (queryUpper.matches("[A-Z]+-\\d+")) { // department + number
            listener.onSearchByDepartmentAndNumber(queryUpper);
        }
        else if (queryUpper.matches("[A-Z]+")) { // department only
            listener.onSearchByDepartment(queryUpper);
        }
        else {
            // assume instructor search if not matching above patterns
            listener.onSearchByInstructor(query);
        }
    }

    public interface OnCourseClickListener {
        void onCourseClick(Course course);
    }

    /**
     * The Adapter class for the Recycler View in the DisplaySearchFragment
     */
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

        /**
         * RecyclerView. Adapter Called when RecyclerView needs a new RecyclerView.ViewHolder
         * of the given type to represent an item.
         *
         * @param parent The ViewGroup into which the new View will be added after it is bound to
         *               an adapter position.
         * @param viewType The view type of the new View.
         *
         * @return the created view holder
         */
        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // inflate item layout
            View itemView = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_course_result, parent, false);
            return new ViewHolder(itemView);
        }

        /**
         * Called by RecyclerView to display the data at the specified position.
         *
         * @param holder The ViewHolder which should be updated to represent the contents of the
         *        item at the given position in the data set.
         * @param position The position of the item within the adapter's data set.
         */
        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Course course = courses.get(position);
            holder.bind(course);
        }

        /**
         * Returns the total number of courses in the data set held by the adapter.
         *
         * @return the total number of courses in the data set held by the adapter.
         */
        @Override
        public int getItemCount() {
            return courses.size();
        }

        /**
         * Represents a reusable recycler view item and associated metadata.
         */
        class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView courseCodeText;
            private final TextView courseTitleText;
            private final TextView instructorText;

            /**
             * Constructor method.
             *
             * @param itemView the items in the view featuring the views to be associated with the holder.
             */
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

            /**
             * Associates the view holder with a specific course, passed in as an argument,
             * making it ready to display.
             *
             * @param course the course to bind the view holder to.
             */
            public void bind(Course course) {
                courseCodeText.setText(course.getKey());
                courseTitleText.setText(course.getTitle());
                instructorText.setText(course.getInstructor());
            }
        }
    }

    /**
     * Shows the results courses in recycler view
     * @param results
     */
    @Override
    public void displaySearchResults(List<Course> results) {
        if (results.isEmpty()) {
            // TEMP COMMENT OUT
            // displayError("No courses found");
        } else {
            // Sort by department, then course number, then section
            results.sort((c1, c2) -> {
                int deptCmp = c1.department.compareToIgnoreCase(c2.department);
                if (deptCmp != 0) return deptCmp;
                // courseCode is in the form number-section (e.g., 203-51)
                String[] c1Parts = c1.courseCode.split("-");
                String[] c2Parts = c2.courseCode.split("-");
                try {
                    int numCmp = Integer.compare(Integer.parseInt(c1Parts[0]), Integer.parseInt(c2Parts[0]));
                    if (numCmp != 0) return numCmp;
                    // Compare section if present
                    if (c1Parts.length > 1 && c2Parts.length > 1) {
                        return Integer.compare(Integer.parseInt(c1Parts[1]), Integer.parseInt(c2Parts[1]));
                    } else if (c1Parts.length > 1) {
                        return 1;
                    } else if (c2Parts.length > 1) {
                        return -1;
                    } else {
                        return 0;
                    }
                } catch (NumberFormatException e) {
                    // fallback to string compare if parsing fails
                    return c1.courseCode.compareToIgnoreCase(c2.courseCode);
                }
            });
            SearchResultsAdapter adapter = new SearchResultsAdapter(results, course -> {
                if (listener != null) {
                    listener.onCourseClickedExample(course);
                }
            });
            binding.searchResultsRecyclerView.setAdapter(adapter);
        }
    }


    /**
     * Shows an error message during the search
     * @param message
     */
    @Override
    public void displayError(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT).show();
    }

}