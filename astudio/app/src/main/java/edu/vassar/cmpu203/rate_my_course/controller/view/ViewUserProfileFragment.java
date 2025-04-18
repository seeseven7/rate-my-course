package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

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


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentViewUserProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String username = getArguments() != null ?
                getArguments().getString("username") : null;

        if (username != null && listener != null) {
            this.user_reviews = ((Controller)requireActivity()).getUserReviews(username);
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
    }

    @Override
    public void setListener(Listener listener) {
        this.listener = listener;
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

        @NonNull
        @Override
        public ViewUserProfileFragment.UserReviewsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_user_review, parent, false);
            return new ViewUserProfileFragment.UserReviewsAdapter.ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewUserProfileFragment.UserReviewsAdapter.ViewHolder holder, int position) {
            Course course = courses.get(position);
            Review review = reviews.get(position);
            holder.bind(course, review);
        }

        @Override
        public int getItemCount() {
            return reviews.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView courseKey;
            private final TextView reviewHeader;
            private final TextView reviewScore;
            private final TextView reviewBody;
            private final TextView reviewTags;
            private final TextView reviewLikes;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                courseKey = itemView.findViewById(R.id.courseKey);
                reviewHeader = itemView.findViewById(R.id.reviewHeader);
                reviewScore = itemView.findViewById(R.id.reviewScore);
                reviewBody = itemView.findViewById(R.id.reviewBody);
                reviewTags = itemView.findViewById(R.id.reviewTags);
                reviewLikes = itemView.findViewById(R.id.reviewLikes);
            }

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