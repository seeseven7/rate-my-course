package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentViewUserProfileBinding;

public class ViewUserProfileFragment extends Fragment implements ViewUserProfileUI {

    private FragmentViewUserProfileBinding binding;
    private Listener listener;
    private Map<Course, Review> user_reviews = new HashMap<>();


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
        // Inflate the layout for this fragment
        binding = FragmentViewUserProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * onViewCreated() overrides method of the same name from superclass. It is called by the
     * android platform after the layout has been inflated, and before the view transitions to the
     * created state.
     *
     * @param view the layout's root view
     * @param savedInstanceState any saved state information to be restored (null if none exists).
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // back functionality should work fine now
        requireActivity().getOnBackPressedDispatcher().addCallback(
            getViewLifecycleOwner(),
            new androidx.activity.OnBackPressedCallback(true) {
                @Override
                public void handleOnBackPressed() {
                    if (listener != null) {
                        listener.onReturn();
                    }
                }
            }
        );

        String username = getArguments() != null ?
                getArguments().getString("username") : null;

        if (username != null && listener != null) {
            this.user_reviews = listener.onGetUserReviews(username);

            // Set hint for usernameText field
            ViewUserProfileFragment.this.binding.usernameText.setHint("Current: " + username);
        }

        String password = getArguments() != null ?
                getArguments().getString("password") : null;
        if (password != null && listener != null) {
            // Set hint for passwordText field
            ViewUserProfileFragment.this.binding.passwordText.setHint("Current: " + password);
        }

        String school = getArguments() != null ?
                getArguments().getString("school") : null;
        if (school != null && listener != null) {
            // Set hint for schoolText field
            ViewUserProfileFragment.this.binding.schoolText.setHint("Current: " + school);
        }



        // initialize RecyclerView once
        binding.userReviewsRecView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.userReviewsRecView.setHasFixedSize(true);
        binding.userReviewsRecView.setAdapter(new UserReviewsAdapter(user_reviews));

        this.binding.returnImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onReturn();
            }
        });

        this.binding.changeUsername.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final Editable username = ViewUserProfileFragment.this.binding.usernameText.getText();
                final String name = username.toString();

                if (name.isBlank()) {
                    Snackbar.make(v, "There are no changes to the existing Username. Please enter the new username in the field Username:", Snackbar.LENGTH_SHORT).show();
                }

                if (ViewUserProfileFragment.this.listener != null) {
                    ViewUserProfileFragment.this.listener.onChangeUsername(name, ViewUserProfileFragment.this);

                    username.clear();
                }
            }
        });
    }

    /**
     * Sets the listener object  to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    @Override
    public <L extends UI.Listener> void setListener(final L listener) {
        if (listener instanceof ViewUserProfileUI.Listener) this.listener = (ViewUserProfileUI.Listener) listener;
    }



    /**
     * Provides a conversion between a list of reviews and the graphical views that
     * represent them in the recycler view.
     */
    private class UserReviewsAdapter extends RecyclerView.Adapter<ViewUserProfileFragment.UserReviewsAdapter.ViewHolder> {

        private final Map<Course, Review> userReviews;
        private final List<Course> courses = new LinkedList<>();
        private final List<Review> reviews = new LinkedList<>();

        public UserReviewsAdapter(Map<Course, Review> userReviews) {
            this.userReviews = userReviews;


            for (Map.Entry<Course, Review> entry : userReviews.entrySet()) {
                Course key = entry.getKey();
                Review review = entry.getValue();

                courses.add(key);
                reviews.add(review);
            }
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
        public ViewUserProfileFragment.UserReviewsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_user_review, parent, false);
            return new ViewUserProfileFragment.UserReviewsAdapter.ViewHolder(view);
        }

        /**
         * Called by RecyclerView to display the data at the specified position.
         *
         * @param holder The ViewHolder which should be updated to represent the contents of the
         *        item at the given position in the data set.
         * @param position The position of the item within the adapter's data set.
         */
        @Override
        public void onBindViewHolder(@NonNull ViewUserProfileFragment.UserReviewsAdapter.ViewHolder holder, int position) {
            Course course = courses.get(position);
            Review review = reviews.get(position);
            holder.bind(course, review);
        }

        /**
         * Returns the total number of courses in the data set held by the adapter.
         *
         * @return the total number of courses in the data set held by the adapter.
         */
        @Override
        public int getItemCount() {
            return reviews.size();
        }

        /**
         * Represents a reusable recycler view item and associated metadata.
         */
        class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView courseKey;
            private final TextView reviewHeader;
            private final TextView reviewScore;
            private final TextView reviewBody;
            private final TextView reviewTags;
            private final TextView reviewLikes;

            /**
             * Constructor method.
             *
             * @param itemView the items in the view featuring the views to be associated with the holder.
             */
            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                courseKey = itemView.findViewById(R.id.courseKey);
                reviewHeader = itemView.findViewById(R.id.reviewHeader);
                reviewScore = itemView.findViewById(R.id.reviewScore);
                reviewBody = itemView.findViewById(R.id.reviewBody);
                reviewTags = itemView.findViewById(R.id.reviewTags);
                reviewLikes = itemView.findViewById(R.id.reviewLikes);
            }

            /**
             * Associates the view holder with a specific course and review, passed in as an argument,
             * making it ready to display.
             *
             * @param course the course to bind the view holder to.
             * @param review the review to bind the view holder to
             */
            public void bind(Course course, Review review) {
                courseKey.setText(course.getKey());
                reviewHeader.setText(review.header);
                reviewScore.setText("Score: " + review.score + "/10");
                reviewBody.setText(review.message);
                reviewTags.setText("Tags: " + String.join(", ", review.tags));
                reviewLikes.setText(review.likes + " likes");
            }
        }
    }
}