# Use case name: Search Courses

## 1. Primary actor and goals
__Student__: Wants to obtain information about specific college courses and the
instructors for each course. Wants accurate student feedback on courses and
instructors to make educated decisions about classes. Wants to access reviews
through the application's search function to achieve such a goal.

## 2. Other stakeholders and their goals
* No stakeholders necessary for this process.

## 3. Preconditions
* Student is identified and logged in
* Student has chosen their school

## 4. Postconditions
* Student has accessed the appropriate course and is able to view the reviews for that particular course

## 5. Workflow

```plantuml
@startuml

skin rose

title Search Courses (casual level)

'define the lanes
|#application|Student|
|#implementation|Application|


start
|Application|
:System shows Search Method;

|Student|
:Select Search Method;
while (Select Search Criteria) is (Edit)
switch (Search Criteria)
  case (Major)
  :Select Major;
  :Select Instructor;
  case (Course code)
  :Enter Course Code;
  :Select Instructor;
  case (Instructor)
  :List courses taught by instructor;
  :Select Course;
endswitch
|Application|
:System displays results;
endwhile (Continue)

:Exit search;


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
stop

@enduml
```


## Sequence Diagram : Search by Course Code

```plantuml
@startuml
mainframe sd: SearchFunction
actor User as student

participant " : UserUI" as display
participant " : Controller" as controller
participant " : Course" as course
participant " : Review" as review

controller -> display : runMainMenu()
display -> student : Show Search Options
student -> display : Enter __Course Code__

display -> controller : handleCourseCodeSearch()
controller --> course : this.currCourse = courses.get(courseCode)
controller -> display : onSearchByCourseCode(courseCode)
display -> student : updateCourseDisplay(course)
display -> student : runReviewMenu(course)

alt Select __See Existing Reviews__
    student -> display : Select __See existing reviews__
    display -> course : course.getReviews()
    display -> student : updateReviewDisplay(review)
else select __Write new review__
    ref over controller, display, course, review
    WriteReview
    end ref
else Select __Back to Main Menu__
    student --> display : Select __Back to Main Menu__
    display --> student : Return to Main Menu
end

@enduml
```

## Sequence Diagram : Search by Department

```plantuml
@startuml
mainframe sd: SearchFunction
actor User as student

participant " : UserUI" as display
participant " : Controller" as controller
participant " : Course" as course
participant " : Review" as review

controller -> display : runMainMenu()
display -> student : Show Search Options
student -> display : Enter __Department__

display -> controller : handleDepartmentSearch();
controller --> course : Obtain lists of courses for department
controller -> display : onSearchByDepartment(department)
display -> student : displayDepartmentCourses(department, courses)
student -> display : Enter __Course Code__

display -> controller : listener.onSearchByCourseCode(choice)
controller --> course : this.currCourse = courses.get(courseCode)


controller -> display : onSearchByCourseCode(choice)
display -> student : updateCourseDisplay(course)
display -> student : runReviewMenu(course)

alt Select __See Existing Reviews__
    student -> display : Select __See existing reviews__
    display -> course : course.getReviews()
    display -> student : updateReviewDisplay(review)
else select __Write new review__
    ref over controller, display, course, review
    WriteReview
    end ref
else Select __Back to Main Menu__
    student --> display : Select __Back to Main Menu__
    display --> student : Return to Main Menu
end

@enduml
```

## Sequence Diagram in Android : Search Courses by Smart Search
```plantuml
@startuml
mainframe sd: SearchCourses
actor User as student

participant "searchField : TextInputEditText" as text
participant "createReview : Button" as button
participant "backToSearch : Button" as back
participant " : DisplaySearchFragment" as display
participant " : DisplayCourseFragment" as fragment
participant " : AddReviewFragment" as addReview
participant "listener : Listener" as listener
participant "course : Course" as course
participant "review : Review" as review

student -> text : Enter course
text --> display : Search information being entered
display -> listener : performSmartSearch()

alt Full Course Code entered
    display -> listener : onSearchByCourseCode(query)
    listener -> course : onSearchByCourseCode(courseCode)
    listener -> fragment : navigateToCourseDetails(Course course)
else Department + Number entered
    display -> listener : onSearchByDepartmentAndNumber(query)
    listener -> course : onSearchByDepartmentAndNumber(deptAndNumber) 
    listener -> display : displaySearchResults(results)
    student -> display : Click on course
    display -> listener: onCourseClickedExample(course)
    listener -> course: onCourseClickedExample(course)
    listener -> fragment : onCourseClickedExample(course)
else Department entered
    display -> listener : onSearchByDepartment(query)
    listener -> course : onSearchByDepartment(department)
    listener -> display : displaySearchResults(results)
    display -> student : Show courses for department
    student -> display : Click on course
    display -> listener: onCourseClickedExample(course)
    listener -> course: onCourseClickedExample(course)
    listener -> fragment : onCourseClickedExample(course)
end

fragment -> student : Show course page for Selected Course

student -> fragment : Scroll through Course Page
alt Create review for Course
    student -> button : Click __Create Review__
    button --> fragment : Clicked create review button
    fragment -> listener : onCreateReview()
    listener -> addReview ** : onCreateReview()
    addReview -> student : Display Add Review Page
    ref over button, addReview, listener, course, review
    WriteReview
    end ref
else Provide Review Feedback
    ref over student, fragment, listener, review
    ProvideReviewFeedback
    end ref
end

student -> back : Click __Back__
back --> fragment : Back button clicked
fragment -> listener : returnToSearch()
listener -> display : Return to search fragment
display -> student : Display Search Screen
@enduml
```




## Sequence Diagram : Search by Instructor

### Searching by Instructor will be added to the Program in Elaboration Iteration Phase 3. It is currently not implemented, and there is no current sequence diagram for the code. We were unable to implement it in Phase 2 due to issues with text to android system migration.