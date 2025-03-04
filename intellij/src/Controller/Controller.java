package Controller;

import Model.Course;
import Model.Review;
import View.CmdLineUI;
import View.UserUI;

import java.util.LinkedList;
import java.util.List;


public class Controller implements UserUI.Listener{

    private final UserUI ui;
    private Course currCourse;
    private Review currReview;


    /**
     * Bootstraps the program.
     *
     * @param args command line arguments (ignored)
     */
    public static void main(String[] args){

        // create ui and controller
        final UserUI ui = new CmdLineUI();
        final Controller controller = new Controller(ui);

        ui.setListener(controller); // connect ui to controller
        ui.runMainMenu(); // run top-level ui
    }

    private Controller(UserUI ui){this.ui = ui;}


}
