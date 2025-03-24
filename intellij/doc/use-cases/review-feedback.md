# Use case name: Review Feedback

## 1. Primary actor and goals
__Student__: wants to obtain information about college classes and the instructors for each course. Wants accurate student feedback on courses and instructors to make educated decisions about classes. Wish to write reviews about courses taken and report on reviews if they are helpful or not.


## 2. Other stakeholders and their goals
* No stakeholders necessary for this process.

## 3. Preconditions
* Student is identified and logged in
* Student has chosen their School
* Student has searched for the chosen course
* Student has found the desired Review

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
:Review Found;

if (What is Feedback?) then (Flag Review)
  :User asked to give Reason;
  |Student|
  :User writes reason for Report;
  |Application|
  :Report Processed;
  :Message Sent to Administrators;
else (Thumbs Up)
  while (User presses Like icon)
    if (Has User liked Review previously?) then (yes)
      :Like removed from Review;
      :Like Count Decreased;
    else (no)
      :Review given Like;
      :Like Count Increased;
  endif
  endwhile
endif
:Return to review page;
stop
@enduml
```

## Sequence Diagram : Review Feedback

```plantuml
@startuml
mainframe sd: ReviewFeedback
actor User as student

participant " : UserUI" as display
participant " : Controller" as controller
participant " : Course" as course
participant " : Review" as review

ref over controller, display, course, review
SearchFunction
end ref

student -> display : Select Review
display --> controller : Get current review
display -> student : updateReviewDisplay()

alt Select __Thumbs Up__ 
    display -> controller : likeReview(times_pressed)
    controller -> review : currReview.updateLikes(times_pressed)
    display -> student : updateReviewDisplay()
else Select __Flag__
    display -> controller : flagReview(times_pressed)
    controller -> review : currReview.flagReview(times_pressed)
    display -> student : updateReviewDisplay()
end

@enduml
```

Note:
- Add controller class in class diagram + sequence diagrams
  - Example: direct methods for updating into the controller and then update the representative classes
- Add "Message for flag"
- Add banned words field in Admin
- Add filter in admin class