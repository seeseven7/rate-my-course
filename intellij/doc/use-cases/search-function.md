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

controller -> display : runMainMenu()
display -> student : Show Search Options
student -> display : Enter __Course Code__

display -> controller : findCourse (code) | look at doing if-else here
controller -> display : updateCourseDisplay (currCourse)
display -> student : Show current course


controller -> course : reviews = currCourse.getReviews
controller -> display : updateReviewDisplay(reviews)
display -> student : Show current reviews

@enduml
```

## Sequence Diagram : Search by CourseId or Instructor

```plantuml
@startuml
actor User as Student

participant " : UserUI" as display
participant " : Controller" as controller
participant " : Course" as course
participant " : Instructor" as instructor


display -> Student : Display search bar
Student -> display : Enter __Search Bar__
Student -> display : Enter courseID or Instructor

display -> course : showCourse(id)
course -> display : Shows Course Page
display -> instructor : showInstructor(name)
instructor -> display : Shows Instructor Page

@enduml
```