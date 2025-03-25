# Test Report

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
8
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

-----------------------
Great professor
9
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 0-----------------------



Course: CMPU-240-51, Instructor: Luke Hunsberger
Options:
1. See existing reviews
2. Write new review
3. Back to main menu
````
...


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
CMPU-240: Theory of Computation - Luke Hunsberger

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
8
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

-----------------------
Great professor
9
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
8
The automata theory section was tough but eye-opening.

 Tags:[theoretical, proof-heavy]Likes: 0-----------------------

Actions: [Like] [Back]
````
>> [enter]
````
-----------------------
Great professor
9
Dr. Hunsberger makes complex topics approachable.

 Tags:[engaging, clear-lectures]Likes: 0-----------------------

Actions: [Like] [Back]
````
>> like
````
~~~ Current Courses ~~~
CMPU-240: Theory of Computation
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
...