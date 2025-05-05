package edu.vassar.cmpu203.rate_my_course.controller.view;

/**
 * Interface that specifies contract that any view for the authentication screen must fulfill.
 */
public interface AuthUI extends UI {

    /**
     * Interface that classes interested in being notified of events happening
     * to the authentication user interface should implement.
     */
    interface Listener extends UI.Listener {
        /**
         * Called to indicate the user's desire to register an account.
         *
         * @param school the user-provided school.
         * @param username the user-provided username.
         * @param password the user-provided password.
         * @param ui the generator of the event.
         */
        void onRegister(String school, String username, String password, AuthUI ui);

        /**
         * Called to indicate the user's desire to sign onto the system.
         *
         * @param school the user-provided school.
         * @param username the user-provided username.
         * @param password the user-provided password.
         * @param ui the generator of the event.
         */
        void onSigninAttempt(String school, String username, String password, AuthUI ui);
    }

    /**
     * Called to convey to the user that account registration was successful.
     */
    void onRegisterSuccess();

    /**
     * Called to convey to the user that the provided credentials are invalid.
     */
    void onInvalidCredentials();

    /**
     * Called to convey to the user that an account with the specified username already exists.
     */
    void onUserAlreadyExists();
}
