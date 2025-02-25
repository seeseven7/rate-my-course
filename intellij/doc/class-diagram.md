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