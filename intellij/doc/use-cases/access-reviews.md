# Use case name: Access Review

## 1. Primary actor and goals
__Student__: Wants to obtain information about specific college courses and the 
instructors for each course. Wants accurate student feedback on courses and 
instructors to make educated decisions about classes. Wants to access reviews
through the application to achieve such a goal.

## 2. Other stakeholders and their goals
* No stakeholders necessary for this process.

## 3. Preconditions
* Student is identified and logged in
* Student has chosen their school
* Student has gone through Search function and selected their course

## 4. Postconditions
* Review is successfully accessed and read

## 5. Workflow
```plantuml
@startuml

skin rose

title Access Review

'define the lanes
|#application|Student|
|#implementation|Application|

|Application|
start
if (Does Class have one Instructor) then (No)
  :System displays Instructors for Course;

|Student|
  :Choose Instructor;
else (Yes)
endif

|Application|
if (Reviews Appear) then (No);
    :Display Message: //No reviews, yet... //;      
else (Yes)
endif

if (User Searches for a Review) then
  |Student|
  :Scrolls through Reviews;
else ()
  |Application|
  :Student enters Review Search Function;
  :Search by Tags;
endif
:Review Found;

|Student|
:Read Review Message;

stop
@enduml
```