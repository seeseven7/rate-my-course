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
while (Choose __Tags__) is (Add Tag)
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
endwhile (Finsh)

|Student|
:Write Review Message;

|Application|
:Review Form Displayed;
:Finalize Review;
:Like Count set to zero;
:Review Submitted and Posted;
:Return to Reviews Page;

|Student|
stop
@enduml
```

## Sequence Diagram : Write Review

```plantuml
@startuml
mainframe sd: WriteReview
actor User as student

participant " : UserUI" as display
participant " : Controller" as controller
participant " : Course" as course
participant " : Review" as review

ref over controller, display, course, review
SearchFunction
end ref

student -> display : Select __Write new review__
student -> display : Enter review information

display -> controller : writeReview()
controller -> course : onAddReview(header, score, message, tags)
course -> review : addReview(header, score, message, tags)

controller -> display : updateCourseDisplay(currCourse)
display -> student : Return to runReviewMenu(course)

@enduml
```