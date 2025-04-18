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


    private class ReviewsAdapter extends RecyclerView.Adapter<ReviewsAdapter.ViewHolder> {
        private final List<Review> reviews;
        private final String currentUserId; // to be implemented with auth later

        public ReviewsAdapter(List<Review> reviews) {
            this.reviews = reviews;
            this.currentUserId = "temp_user_id"; // to be implmented with auth later
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_review, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Review review = reviews.get(position);
            holder.bind(review);
        }

        @Override
        public int getItemCount() {
            return reviews.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView reviewHeader;
            private final TextView reviewScore;
            private final TextView reviewBody;
            private final TextView reviewTags;
            private final TextView reviewLikes;
            private final Button likeButton;
            private final Button flagButton;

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

            private void updateLikeButton(Review review) {
                boolean isLiked = review.likedByUsers.contains(currentUserId);
                likeButton.setText(isLiked ? "Unlike" : "Like");
                reviewLikes.setText(review.likes + " likes");
            }

            private void updateFlagButton(Review review) {
                flagButton.setText(review.flagged ? "Flagged" : "Flag");
                flagButton.setBackgroundColor(review.flagged ?
                        ContextCompat.getColor(itemView.getContext(), R.color.red) :
                        ContextCompat.getColor(itemView.getContext(), R.color.gray));
            }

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

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDisplayCourseBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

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
        
    }

    // sets listener for fragment
    @Override
    public void setListener(final DisplayCourseUI.Listener listener) { this.listener = listener; }
}