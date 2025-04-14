package View;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.snackbar.Snackbar;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import Model.Course;
import Model.Review;
import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentDisplayReviewsBinding;
import edu.vassar.cmpu203.rate_my_course.databinding.ReviewsBinding;


public class DisplayReviewsFragment extends Fragment implements DisplayReviewsUI{


    private FragmentDisplayReviewsBinding binding;
    private View.DisplayReviewsUI.Listener listener;
    private final ReviewsAdapter reviewsAdapter = new ReviewsAdapter();


    public DisplayReviewsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        this.binding = FragmentDisplayReviewsBinding.inflate(inflater);
        return this.binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.binding.writeReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });


        // attach click listener to done button
        // we're using a lambda expression (i.e., an anonymous function) here, for conciseness
        this.binding.returnToMenu.setOnClickListener((v) -> {

        });
    }


    void onLikeReview(Course course, Review review){

    }




    void onFlagReview(Course course, Review review){

    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    @Override
    public void setListener(final DisplayReviewsUI.Listener listener){
        this.listener = listener;
    }

    /**
     * Updates to display reviews for course
     * @param reviews are the list of reviews being displayed.
     */
    @Override
    public void updateReviewDisplay(List<Review> reviews){
        this.reviewsAdapter.updateData(reviews);
    }
    @Override
    public void displayReviewActions(Course course, Review review){

    }


    /**
     * Provides a conversion between a list of reviews and the graphical views that
     * represent them in the recycler view.
     */
    private class ReviewsAdapter extends RecyclerView.Adapter<ReviewsAdapter.ViewHolder> {

        List<Review> listreviews = new LinkedList<>();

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
            ReviewsBinding binding = ReviewsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new ViewHolder(binding);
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
            holder.bind(listreviews.get(position));
        }

        /**
         * Returns the total number of reviews in the data set held by the adapter.
         *
         * @return the total number of reviews in the data set held by the adapter.
         */
        @Override
        public int getItemCount() { return listreviews.size(); }

        /**
         * Notifies the adapter of changes in the data set to be displayed.
         *
         * @param review the reviews to be displayed.
         */
        public void updateData(@NonNull List<Review> review) {
            this.listreviews = review;
            this.notifyDataSetChanged();
        }

        /**
         * Represents a reusable recycler view item and associated metadata.
         */
        private class ViewHolder extends RecyclerView.ViewHolder {
            private final ReviewsBinding binding;

            /**
             * Constructor method.
             *
             * @param binding the view binding featuring the graphical views to be associated with the holder.
             */
            public ViewHolder(@NonNull final ReviewsBinding binding) {
                super(binding.getRoot());
                this.binding = binding;

                /**
                this.binding.imageButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        int pos = getAdapterPosition();
                        AddItemsFragment.this.listener.onDeleteItem(pos, AddItemsFragment.this);
                    }
                });
                */
            }

            /**
             * Associates the view holder with a specific line item, passed in as an argument,
             * making it ready to display.
             *
             * @param review the line item to bind the view holder to.
             */
            public void bind(Review review) {
                this.binding.reviewText.setText(review.toString());
            }
        }
    }
}