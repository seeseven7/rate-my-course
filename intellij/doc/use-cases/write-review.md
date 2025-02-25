# Use case name: Write Review

## 1. Primary actor and goals
__Student__: wants to obtain information about college classes and the instructors for each course. Wants accurate student feedback on courses and instructors to make educated decisions about classes. Wish to write reviews about courses taken and report on reviews if they are helpful or not.


## 2. Other stakeholders and their goals

* No stakeholders necessary for this process.

## 3. Preconditions
* Student is identified and logged in
* Student has chosen their school
* Student has searched for the chosen course
* Student has selected the desired Instructor

## 4. Postconditions
* Review is successfully posted
* Review Count for instructor specific course is updated

## 5. Workflow

```plantuml
@startuml

skin rose

title Write Review (casual level)

'define the lanes
|#application|Student|
|#implementation|Application|

|Application|
Start
:Reviews Appear;
:Open __Write Review__ menu;
:Choose __Tags__;
while (Do Tags Exist?) is (No)
  :Display Message //  Tag does not Exist//;
  if (Create custom Tag?) then (Yes)
    :Create Custom Tag;
    while (Tag more than 20 characters?) is (Yes)
    :Display Message //  Tag is more than 20 characters. Please Try again//;
    :Create Custom Tag;
    endwhile (No)
    :Custom Tag Processed;
  else (No)
    :Continue with existing Tags;
  endif

endwhile (Yes)

|Student|
:Write Review Message;

|Application|
:Review Submitted;
:Review Posted;
:Return to Reviews Page;

|Student|
stop
@enduml
```

## Sequence Diagram : Write Review

```plantuml
@startuml
actor User as Student

participant " : UserUI" as display
participant " : Course" as course
participant " : Review" as review

display -> Student : Display Course Reviews
Student -> display : Select __Add Review__

display -> course : createReview()
course -> review : createReview()

@enduml
```