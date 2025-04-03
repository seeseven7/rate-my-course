package View;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import Model.Course;
import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.databinding.FragmentAddReviewBinding;


public class AddReviewFragment extends Fragment implements AddReviewUI{

    private FragmentAddReviewBinding binding;
    private Listener listener;




    public AddReviewFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment AddReviewFragment.
     */
    // TODO: Rename and change types and number of parameters
    /**
    public static AddReviewFragment newInstance(String param1, String param2) {
        AddReviewFragment fragment = new AddReviewFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }
    */

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        this.binding = FragmentAddReviewBinding.inflate(inflater);
        return this.binding.getRoot();
    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    @Override
    public void setListener(final Listener listener) { this.listener = listener; }

    @Override
    public void updateCourseDisplay(Course course) {

    }

}