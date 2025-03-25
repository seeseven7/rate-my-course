# CMPU-203 S25 - Team 2J

## Prototype Functionality and Features Implemented
**Course Search**
- By course code (e.g., `CMPU-240-52`)
- By department (e.g., `CMPU`)

**Review System**
- Write reviews with headers, messages, and tags
- Like existing reviews
- View all reviews for a course

**Sample Data**
- Preloaded courses in CMPU and ART departments
- Sample reviews with realistic ratings

## Limitations and Assumptions
- Navigation is limited to a text based system, thus
accessibility is limited
- Accessing the user profile, instructor profile, etc., 
is not implemented as to keep the interface readable
- Admin functions are not implemented as the application
does not feature users in this phase, simply limited
to core functionality instead.
- There is no database of classes that the application
pulls from. Thus, there are sample courses and reviews hard
coded into the application, while every review added is stored
in that run's memory.


## How to Run the Prototype
Running is simple: __the main function is located in
the Controller.java class.__

The Command Line UI makes
sure to guide the user through the options by specifying
what number or string corresponds to each option. Navigation
is done through typing to select an option.

__Note on Seeing Existing Reviews:__ inputting anything but "like" or "back"
will simply take the user to the following review for the course.

## Sample Courses
- CMPU-240-51, Luke Hunsberger (2 Reviews)
- CMPU-240-52, Thomas Wood (2 Reviews)
- ART-106-51, Brian Lukacher (2 Reviews)

The program is fairly straight forward and no additional
arguments or instructions are needed.

