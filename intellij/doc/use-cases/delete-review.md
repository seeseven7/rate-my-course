# Use case name: Delete Review

## 1. Primary actor and goals
__Administrator__: Wishes to delete a review that a user made. Wants the app to not get cluttered with outdated reviews.

## 2. Other stakeholders and their goals
* __Student__: Do not want to see unhelpful reviews.

## 3. Preconditions
* Administrator has searched for Student profile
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
|#application|Administrator|
|#implementation|Application|

|Administrator|
start
:Select Student Profile;

|Application|
:Select __Delete User Review__;
if (Does User have one Review) then (No)
  :System displays Reviews for User;
  |Administrator|
  :Select Review;
else (Yes)
endif

|Application|
:Review Accessed;

|Administrator|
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