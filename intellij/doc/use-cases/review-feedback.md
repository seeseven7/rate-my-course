# Use case name: Review Feedback

## 1. Primary actor and goals
__Student__: wants to obtain information about college classes and the instructors for each course. Wants accurate student feedback on courses and instructors to make educated decisions about classes. Wish to write reviews about courses taken and report on reviews if they are helpful or not.


## 2. Other stakeholders and their goals
* No stakeholders necessary for this process.

## 3. Preconditions
* Student is identified and logged in
* Student has chosen their School
* Student has searched for the chosen course

## 4. Postconditions
* Review is flagged for Administrator action OR
* Review receives a like and the count on the review is increased

## 5. Workflow

```plantuml
@startuml

skin rose

title Review Feedback (casual level)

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
:Reviews Appear;

if (User Searches for a Review) then
  |Student|
  :Scrolls through Reviews;
else ()
  |Application|
  :Student enters Review Search Function;
  :Search by Tags;
endif

:Review Found;

if (What is Feedback?) then (Flag Review)
  :User asked to give Reason;
  |Student|
  :User writes reason for Report;
  |Application|
  :Report Processed;
  :Message Sent to Administrators;
else (Thumbs Up)
  :Review given Like;
  :Like Count Increased;
endif
:Return to review page;
stop
@enduml
```