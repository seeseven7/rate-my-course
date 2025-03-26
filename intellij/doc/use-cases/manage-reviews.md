# Use case name: Manage Reviews

## 1. Primary actor and goals
__Administrator__: Wishes to manage flagged reviews, primarily for purposes of deleting the review that a user made. Wants the app to not get cluttered with outdated reviews.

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

title Manage Reviews

'define the lanes
|#application|Administrator|
|#implementation|Application|

|Application|
start
:Display Flagged Reviews List;

|Application|
:Select Flagged Review;

|Application|
:Review Accessed;

|Administrator|
:Select Delete Review Option;

|Application|
if (Delete Review?) then (Yes)
    :Confirmation Screen;
    :Deletion Processed;
    :Display Deletion Confirmation;
    
else (No)
    :Remove Review from Flagged List;
    :Change Review Flagged Status;
endif
:Return to Flagged Reviews List;
stop
@enduml
```