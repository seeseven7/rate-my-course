package edu.vassar.cmpu203.rate_my_course.controller.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.snackbar.Snackbar;

import java.util.Arrays;
import java.util.List;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentAddReviewBinding;


public class AddReviewFragment extends Fragment implements AddReviewUI{

    private FragmentAddReviewBinding binding;
    private Listener listener;

    //
    public AddReviewFragment() {
        // Required empty public constructor
    }
    /**
     * Called when it's time to create the view.
     *
     * @param inflater The LayoutInflater object that can be used to inflate
     * any views in the fragment,
     * @param container If non-null, this is the parent view that the fragment's
     * UI should be attached to.  The fragment should not add the view itself,
     * but this can be used to generate the LayoutParams of the view.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     *
     * @return the fragment's root view.
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        this.binding = FragmentAddReviewBinding.inflate(inflater);
        return this.binding.getRoot();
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
                        listener.onGoBackFromAddReview();
                    }
                }
            }
        );

        this.binding.createButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // get review header
                final Editable titleEditable = AddReviewFragment.this.binding.reviewHeader.getText();
                final String header = titleEditable.toString();

                // get review message
                final Editable bodyEditable = AddReviewFragment.this.binding.reviewBody.getText();
                final String message = bodyEditable.toString();

                // get review score
                final Editable scoreEditable = AddReviewFragment.this.binding.reviewScore.getText();
                final String score = scoreEditable.toString();

                // get review tags
                final Editable tagsEditable = AddReviewFragment.this.binding.reviewTags.getText();
                final String tag = tagsEditable.toString();


                if (header.isBlank() || message.isBlank() || score.isBlank()) {
                    Snackbar.make(view, "One of the Review Fields is empty. Please complete all sections.", Snackbar.LENGTH_LONG).show();
                    return;
                }

                final int scoreDec = Integer.parseInt(score); // convert quantity to integer

                final List<String> tags = Arrays.asList(tag.split(", "));

                if (AddReviewFragment.this.listener != null) { // notify listener
                    AddReviewFragment.this.listener.onAddReview(header, scoreDec, message, tags, AddReviewFragment.this);

                    // clear fields to make them ready for the next item
                    titleEditable.clear();
                    bodyEditable.clear();
                    scoreEditable.clear();
                    tagsEditable.clear();

                }
            }
        });


        // attach click listener to done button
        // we're using a lambda expression (i.e., an anonymous function) here, for conciseness
        this.binding.cancelButton.setOnClickListener((v) -> {
            listener.onGoBackFromAddReview();
        });
    }


    /**
     * Sets the listener object  to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    @Override
    public <L extends UI.Listener> void setListener(final L listener) {
        if (listener instanceof AddReviewUI.Listener) this.listener = (AddReviewUI.Listener) listener;
    }

}