package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.Serializable;
import java.util.List;
import java.util.Locale;

import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentDisplayCourseBinding;

public class DisplayCourseFragment extends Fragment implements DisplayCourseUI {
    private FragmentDisplayCourseBinding binding;
    private DisplayCourseUI.Listener listener;
    private Course course;

    /**
     * The Adapter class for the Recycler View in the DisplaySearchFragment
     */
    private class ReviewsAdapter extends RecyclerView.Adapter<ReviewsAdapter.ViewHolder> {
        private final List<Review> reviews;
        private final String currentUserId; // to be implemented with auth later

        public ReviewsAdapter(List<Review> reviews) {
            this.reviews = reviews;
            this.currentUserId = "temp_user_id"; // to be implmented with auth later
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
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_review, parent, false);
            return new ViewHolder(view);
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
            Review review = reviews.get(position);
            holder.bind(review);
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
            private final TextView reviewHeader;
            private final TextView reviewScore;
            private final TextView reviewBody;
            private final TextView reviewTags;
            private final TextView reviewLikes;
            private final Button likeButton;
            private final Button flagButton;

            /**
             * Constructor method.
             *
             * @param itemView the items in the view featuring the views to be associated with the holder.
             */
            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                reviewHeader = itemView.findViewById(R.id.reviewHeader);
                reviewScore = itemView.findViewById(R.id.reviewScore);
                reviewBody = itemView.findViewById(R.id.reviewBody);
                reviewTags = itemView.findViewById(R.id.reviewTags);
                reviewLikes = itemView.findViewById(R.id.reviewLikes);
                likeButton = itemView.findViewById(R.id.likeButton);
                flagButton = itemView.findViewById(R.id.flagButton);

                likeButton.setOnClickListener(v -> {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Review review = reviews.get(position);
                        review.toggleLike(currentUserId);
                        updateLikeButton(review);
                        notifyItemChanged(position);
                    }
                });

                flagButton.setOnClickListener(v -> {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Review review = reviews.get(position);
                        review.toggleFlag();
                        updateFlagButton(review);
                        Toast.makeText(itemView.getContext(),
                                "Review flagged!", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            /**
             * Updates the like button
             * @param review
             */
            private void updateLikeButton(Review review) {
                boolean isLiked = review.likedByUsers.contains(currentUserId);
                likeButton.setText(isLiked ? "Unlike" : "Like");
                reviewLikes.setText(review.likes + " likes");
            }

            /**
             * Updates the Flag button
             * @param review
             */
            private void updateFlagButton(Review review) {
                flagButton.setText(review.flagged ? "Flagged" : "Flag");
                flagButton.setBackgroundColor(review.flagged ?
                        ContextCompat.getColor(itemView.getContext(), R.color.red) :
                        ContextCompat.getColor(itemView.getContext(), R.color.gray));
            }

            /**
             * Associates the view holder with a specific review, passed in as an argument,
             * making it ready to display.
             *
             * @param review the review to bind the view holder to.
             */
            public void bind(Review review) {
                reviewHeader.setText(review.header);
                reviewScore.setText("Score: " + review.score + "/10");
                reviewBody.setText(review.message);
                reviewTags.setText("Tags: " + String.join(", ", review.tags));
                reviewLikes.setText(review.likes + " likes");
                updateLikeButton(review);
                updateFlagButton(review);
            }
        }
    }

    public static DisplayCourseFragment newInstance(Course course) {
        DisplayCourseFragment fragment = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", (Serializable) course);
        fragment.setArguments(args);
        return fragment;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDisplayCourseBinding.inflate(inflater, container, false);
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

        Course course = (Course) getArguments().getSerializable("course");

        // set course info
        binding.courseName.setText(course.getTitle());
        binding.courseCode.setText(course.getKey());
        binding.professorName.setText("Instructor: " + course.getInstructor());
        binding.avgScore.setText(String.format("Average: %.1f/10", course.getAvgScore()));

        // set up reviews RecyclerView
        binding.reviewsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.reviewsRecyclerView.setAdapter(new ReviewsAdapter(course.getReviews()));

        // set up button click listeners
        binding.createReviewButton.setOnClickListener(v -> {
            listener.onCreateReview();
        });

        // set up back button click listener
        requireActivity().getOnBackPressedDispatcher().addCallback(
                getViewLifecycleOwner(),
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        returnToSearch();
                    }
                }
        );

        // WIP, supposed to return to search screen
        binding.backToSearchButton.setOnClickListener(v -> {
            listener.returnToSearch();
        });

        // update average score display
        float avgScore = course.getAvgScore();
        String avgText;

        if (avgScore > 0) {
            avgText = String.format(Locale.getDefault(),
                    "Average Score: %.1f/10\n(%d reviews)",
                    avgScore,
                    course.getReviews().size());
        } else {
            avgText = "No reviews yet";
        }

        binding.avgScore.setText(avgText);
    }

    // WIP, helper method to return to search display fragment; implemented in controller
    private void returnToSearch() {
        if (listener != null) {
            listener.returnToSearch();
        }
    }

    /**
     * Sets the listener object  to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    @Override
    public <L extends UI.Listener> void setListener(final L listener) {
        if (listener instanceof DisplayCourseUI.Listener) this.listener = (DisplayCourseUI.Listener) listener;
    }
}