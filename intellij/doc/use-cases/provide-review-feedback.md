# Use case name: Provide Review Feedback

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

title Provide Review Feedback (casual level)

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

## Sequence Diagram : Provide Review Feedback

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

display -> student : displayReviewActions(course, review)
student -> display : Read Review


alt Write __//Like//__
    student -> display : Write __//Like//__
    display -> controller : displayReviewActions(course, review)
    controller -> review : onLikeReview(course, review)
    controller -> display : updateCourseDisplay(course)
else Write __//Flag//__
    student -> display : Write __//Flag//__
    display -> controller : displayReviewActions(course, review)
    controller -> review : onFlagReview(course, review)
    controller -> display : updateCourseDisplay(course)
end

display -> student : Return to runReviewMenu(course)
@enduml
```
## Sequence Diagram in Android : Provide Review Feedback
```plantuml
@startuml
mainframe sd: ReviewFeedback
actor User as student

participant "likeButton : Button" as like
participant "flagButton : Button" as flag
participant " : DisplayReviewsFragment" as display
participant "listener : Listener" as listener
participant " : Review" as review


alt Click __"Like"__
    student -> like : Click "Like"
    alt "Like" clicked
        like --> display : Like Button Clicked
        display -> listener : onLikeReview()
        listener -> review : addLike()
        listener -> display : updateReviewInfo()
        display -> student : Show updated Information
    else "Like" clicked again
        like --> display : Like Button Clicked
        display -> listener : onLikeReview()
        listener -> review : decreaseLike()
        listener -> display : updateReviewInfo()
        display -> student : Show updated Information
    end
else Click __"Flag"__
    student -> flag: Click "Flag"
    alt "Flag" clicked
        flag --> display : Flag Button Clicked
        display -> listener : onFlagReview()
        listener -> review : flagReview()
        listener -> display : updateReviewInfo()
        display -> student : Show updated Information
    else "Flag" clicked again
        flag --> display : Flag Button Clicked
        display -> listener : onLikeReview()
        listener -> review : flagReview()
        listener -> display : updateReviewInfo()
        display -> student : Show updated Information
    end
end 

@enduml
```