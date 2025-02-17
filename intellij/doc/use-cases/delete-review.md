# Use case name: Delete Review

## 1. Primary actor and goals
__Student__: wishes to delete a review they had previously written and posted for 
various reasons.

## 2. Other stakeholders and their goals
* __Administrator__: wants the app to not get cluttered with outdated reviews.

## 3. Preconditions
* Student is identified and logged in
* Student has chosen their School
* Student has searched for the chosen course
* Student has written a review at least once before

## 4. Postconditions
* Student successfully deletes selected review
* Review is removed from app database, does not appear in course page

## 5. Workflow

```plantuml
@startuml

skin rose

title Delete Review

'define the lanes
|#application|Student|
|#implementation|Application|

|Student|
start
:Select Student Profile;

|Application|
if (Does User have one Review) then (No)
  :System displays Reviews for User;
  |Student|
  :Select Review;
else (Yes)
endif

|Application|
:Review Accessed;

|Student|
:Select Delete Review Option;

|Application|
if (Delete Review?) then (Yes)
    :Confirmation Screen;
    :Deletion Processed;
    :Display Message: //Review Removed Successfully.//;
    
else (No)
    :Return to Accessed Review;
endif
:Return to Student Profile Page;
stop
@enduml
```