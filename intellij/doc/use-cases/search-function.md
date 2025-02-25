# Use case name: Search Function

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
* Administrator has successfully accessed user profile
* Administrator deletes the student profile OR
* Administrator edits user information OR
* Administrator creates user

## 5. Workflow

```plantuml
@startuml

skin rose

title Manage Users (casual level)

'define the lanes
|#application|Student|
|#implementation|Application|

|Student|
start
:Select Search Method;

|Application|
if (Search by Instructor?) then (No)
    if (Search Method) then (Write Search)
        |Student|
        :Enter in Course Code;
        |Application|
        :Application Matches Code with Database;
        :Course Found;
    else (Major List)
        |Student|
        :Scroll Through Major List;
        |Application|
        :Select Major;
        |Student|
        :Scroll Through Course List;
        |Application|
        :Course Found;
    endif
    |Application|
    :Course Page;
    if (Does Class Have One Instructor?) then (No)
        :System Displays Instructors for Course;
        |Student|
        :Choose Instructor;
    else (Yes)
    endif
else (Yes)
    |Application|
    :List courses taught by Instructor;
    :Select Course;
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
stop

@enduml
```


## Sequence Diagram : Search by CourseId or Instructor

```plantuml
@startuml
actor User as Student

participant " : UserUI" as display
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