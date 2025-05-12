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
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentViewUserProfileBinding;

public class ViewUserProfileFragment extends Fragment implements ViewUserProfileUI {

    private FragmentViewUserProfileBinding binding;
    private Listener listener;
    private User user;
    private final UserReviewsAdapter userReviewsAdapter;

    public ViewUserProfileFragment(User user) {
        this.user = user;
        userReviewsAdapter = new UserReviewsAdapter(user.getUserReviews());
    }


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
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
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

        String username = user.getUsername();
        String authKey = user.getAuthKey();
        String school = user.getSchool();
        Map<Course, Review> userReviews = user.getUserReviews();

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

        binding.usernameLayout.setHint("Username:   " + username);
        binding.passwordLayout.setHint("Password:   " + authKey);
        binding.schoolLayout.setHint("School Name:  " + school);
//        binding.usernameText.setText(username);
//        binding.passwordText.setText("Current: " + authKey);
//        binding.schoolText.setText(school);



        // initialize RecyclerView once
        binding.userReviewsRecView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.userReviewsRecView.setHasFixedSize(true);
        binding.userReviewsRecView.setAdapter(new UserReviewsAdapter(userReviews));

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
        this.binding.changePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final Editable password = ViewUserProfileFragment.this.binding.passwordText.getText();
                final String name = password.toString();

                if (name.isBlank()) {
                    Snackbar.make(v, "There are no changes to the existing Password. Please enter the new password", Snackbar.LENGTH_SHORT).show();
                }

                if (ViewUserProfileFragment.this.listener != null) {
                    ViewUserProfileFragment.this.listener.onChangePassword(name, ViewUserProfileFragment.this);

                    password.clear();
                }
            }
        });
        this.binding.changeSchool.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final Editable school = ViewUserProfileFragment.this.binding.schoolText.getText();
                final String name = school.toString();

                if (name.isBlank()) {
                    Snackbar.make(v, "There are no changes to the existing School. Please enter the new school", Snackbar.LENGTH_SHORT).show();
                }

                if (ViewUserProfileFragment.this.listener != null) {
                    ViewUserProfileFragment.this.listener.onChangeSchool(name, ViewUserProfileFragment.this);

                    school.clear();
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

    @Override
    public void updateUserDisplay(User user) {
        this.user = user;
        String username = user.getUsername();
        String authKey = user.getAuthKey();
        String school = user.getSchool();

        binding.usernameLayout.setHint("Username:   " + username);
        binding.passwordLayout.setHint("Password:   " + authKey);
        binding.schoolLayout.setHint("School Name:  " + school);
        Map<Course, Review> userReviews = user.getUserReviews();

        this.userReviewsAdapter.updateData(userReviews);
    }

    /**
     * Provides a conversion between a list of reviews and the graphical views that
     * represent them in the recycler view.
     */
    private class UserReviewsAdapter extends RecyclerView.Adapter<ViewUserProfileFragment.UserReviewsAdapter.ViewHolder> {

        private Map<Course, Review> userReviews;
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
         * Notifies the adapter of changes in the data set to be displayed.
         *
         * @param userReviews the user reviews to be displayed.
         */
        public void updateData(@NonNull Map<Course, Review> userReviews) {
            this.userReviews = userReviews;

            courses.clear();
            reviews.clear();

            for (Map.Entry<Course, Review> entry : userReviews.entrySet()) {
                courses.add(entry.getKey());
                reviews.add(entry.getValue());
            }

            this.notifyDataSetChanged();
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
            private final ImageButton deleteButton;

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
                deleteButton = itemView.findViewById(R.id.deleteButton);
            }

            /**
             * Associates the view holder with a specific course and review, passed in as an argument,
             * making it ready to display.
             *
             * @param course the course to bind the view holder to.
             * @param review the review to bind the view holder to
             */
            public void bind(Course course, Review review) {
                courseKey.setText(course.getId());
                reviewHeader.setText(review.header);
                reviewScore.setText("Score: " + review.score + "/10");
                reviewBody.setText(review.message);
                // null-safe tag display
                if (review.tags != null && !review.tags.isEmpty()) {
                    reviewTags.setText("Tags: " + String.join(", ", review.tags));
                } else {
                    reviewTags.setText("Tags: None");
                }
                reviewLikes.setText(review.likes + " likes");

                deleteButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (listener != null) {
                            listener.onDeleteReview(review, ViewUserProfileFragment.this);
                        }
                    }
                });
            }
        }
    }
}