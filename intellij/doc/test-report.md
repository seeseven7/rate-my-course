# Test Report

### Android Testing Documentation is Below this:

## Command Line Testing

No unit tests were created for this iteration.
Testing was done through trials such as the following:

Text closed by (````) represents output by the application.
Text preceded by (>>) represents input by the user.

### Search by Course Code and Write a Review

````
Welcome to Rate my Course!

Select a Search Option: Course Code, Department, Exit
````
>> Course Code
````
Enter Course Code (e.g., CMPU-240-51): 
````
>> CMPU-240-51
````
~~~ Current Courses ~~~
CMPU-240-51: Theory of Computation
Instructor: Luke Hunsberger
Average Score: 8.5
Schedule: MWF 10:30-11:45

--- Reviews ---
-----------------------
Challenging but rewarding
9
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

-----------------------
Great professor
8
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 0-----------------------



Course: CMPU-240-51, Instructor: Luke Hunsberger
Options:
1. See existing reviews
2. Write new review
3. Back to main menu
````
>> 2
````
Insert a Header for the Review:
````
>> Awesome but work-heavy
````
How would you rate the class out of 10? 
````
>> 8
````
What is your Review? 
````
>> I wasn't aware of the intricacies of these simple computational models, but prof. Hunsberger made sure to explain well
````
Insert Tags (comma separated, or 'skip' for no tags): 
````
>> skip
````
~~~ Current Courses ~~~
CMPU-240-51: Theory of Computation
Instructor: Luke Hunsberger
Average Score: 8.333333
Schedule: MWF 10:30-11:45

--- Reviews ---
-----------------------
Challenging but rewarding
9
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

-----------------------
Great professor
8
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 0-----------------------

-----------------------
Awesome but work-heavy
8
I wasn't aware of the intricacies of these simple computational models, but prof. Hunsberger made sure to explain well

 Tags:[]Likes: 0-----------------------


Review added successfully!

Course: CMPU-240-51, Instructor: Luke Hunsberger
Options:
1. See existing reviews
2. Write new review
3. Back to main menu
````
- successfully searches course through course code
- successfully creates a review and adds to list of reviews
- successfully updates average score for course


### Search by Department and Like Review
````
Welcome to Rate my Course!

Select a Search Option: Course Code, Department, Exit
````
>> Department
````
Enter Department Code (e.g., CMPU):
````
>> CMPU
````
--- Courses in CMPU ---
CMPU-240-51: Theory of Computation - Luke Hunsberger
CMPU-240-52: Theory of Computation - Thomas Wood

Select a course to view details (or 'back'):
````
>> CMPU-240-51
````
~~~ Current Courses ~~~
CMPU-240-51: Theory of Computation
Instructor: Luke Hunsberger
Average Score: 8.5
Schedule: MWF 10:30-11:45

--- Reviews ---
-----------------------
Challenging but rewarding
9
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

-----------------------
Great professor
8
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 0-----------------------



Course: CMPU-240-51, Instructor: Luke Hunsberger
Options:
1. See existing reviews
2. Write new review
3. Back to main menu
````
>> 1
````
--- Reviews for CMPU-240-51 ---
-----------------------
Challenging but rewarding
9
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

Actions: [Like] [Back]
````
>> [enter]
````
-----------------------
Great professor
8
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 0-----------------------

Actions: [Like] [Back]
````
>> like
````
~~~ Current Courses ~~~
CMPU-240-51: Theory of Computation
Instructor: Luke Hunsberger
Average Score: 8.5
Schedule: MWF 10:30-11:45

--- Reviews ---
-----------------------
Challenging but rewarding
9
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

-----------------------
Great professor
8
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 1-----------------------



Course: CMPU-240-51, Instructor: Luke Hunsberger
Options:
1. See existing reviews
2. Write new review
3. Back to main menu
````
- successfully search course through department list
- successfully iterates through reviews and likes the selected review

## Android Testing

### Unit Testing

Unit tests are present in the Unit Test folder of the
Android project. Successful use of JUnit tests helped
create error cases and debug methods.

### System Testing

Similar to Unit tests, each screen was thoroughly tested
through JUnit and Espresso. Once again, successful use of
these tests allowed us to create error cases and handle
transitions between fragments better.