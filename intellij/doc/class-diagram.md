# Class Diagram
Slice of current system iteration!

```plantuml
@startuml
hide circle
hide empty methods


' classes
class Student{
    Id
    reviews
}
class Review{
    likes
    flag
    message
    tags
}
class Course{
    department
    courseCode
    title
    days
    time
    instructor
}
class Instructor{
    name
    currCourse
    courses
}
class Admin{
    listBannedWords
}
class Controller{
    currCourse
    currReview
}

' associations
Student "1" - "1" Review : \tWrites\t\t
Student "2" - "2" Review : \tLikes\t\t
Student "3" - "3" Review : \tFlags\t\t
Student "1" -right- "1" Course : \tSearched-for\t\t
Student "1" -- "1" Instructor : \tSearched-for\t\t

Course "1" -left- "1" Review : \tContains\t\t
Course "1" -up- "1" Instructor : \tContains\t\t

@enduml
```

```plantuml
@startuml
'skinparam classAttributeIconSize 0
set namespaceSeparator none

class Course{
 +department : String
 +courseCode : String
 +title : String
 +days : String
 +time : String
 +instructor : String
 +reviews : List<Review>
 +avgScore : float
 
 +getKey() : String
 +setAvgScore()
 +getReviews() : List<Review>
 +toString() : String
 +addReviews(header : String, score : int, message : String, tags : List<String>)
}

class Review{
 +header : String
 +score : int
 +likes : int
 +flagged : boolean
 +message : String
 +tags : List<String>
 
 +flagReview()
 +addLike()
 +toString() : String
}

class Instructor{
 +name : String
 +presCourses : List<Course>
 +pastCourses : List<Course>
}

class Controller{
 -ui : UserUI 
 -courses : Map<String, Course>
 -currCourse : Course
 -currReview : Review

 +Controller(ui : UserUI)
 +main(args : String[])
}

class CmdLineUI{
 -isScanner : Scanner
 -ostream : PrintStream
 +CmdLineUI()
}

interface UserUI{
 +setListener()
 +runMainMenu()
 +runReviewMenu(course : Course)
 +updateCourseDisplay(course : Course)
 +updateReviewDisplay(review : Review)
 +displayReviewActions(course : Course, review : Review)
 +displayDepartmentCourses(department : String, courses : List<Course>)
}

interface UI.Listener{
 +onExit()
 +onAddReview(header : String, score : int, message : String, tags : List<String>)
 +onSearchByDepartment(department : String)
 +onLikeReview(course : Course, review : Review)
 +onSearchByCourseCode(courseCode : String)
}

UserUI <|.. CmdLineUI
@enduml
```