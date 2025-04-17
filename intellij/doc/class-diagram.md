# Class Diagram
Slice of current system iteration!



```plantuml
@startuml
'skinparam classAttributeIconSize 0
set namespaceSeparator none

class User{
 +id : int
}


class Admin{
 +listBannedWords : List<String>
}

class Course{
 +department : String
 +courseCode : String
 +title : String
 +days : String
 +time : String
 +instructor : String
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
}


class Controller{
 +Controller(ui : UserUI)
 {static} +main(args : String[])
}

class CmdLineUI{
 -isScanner : Scanner
 -ostream : PrintStream
 +CmdLineUI()
}

interface UserUI{
 +setListener(listener : UserUI.Listener)
 +runMainMenu()
 +runReviewMenu(course : Course)
 +updateCourseDisplay(course : Course)
 +updateReviewDisplay(review : Review)
 +displayReviewActions(course : Course, review : Review)
 +displayDepartmentCourses(department : String, courses : List<Course>)
}


interface UserUI.Listener{
 +onExit()
 +onAddReview(header : String, score : int, message : String, tags : List<String>)
 +onSearchByDepartment(department : String)
 +onLikeReview(course : Course, review : Review)
 +onSearchByCourseCode(courseCode : String)
}

User *- "(1..*)\nreviewsMade\n{List}" Review : \t\t\t\t

Course "1" *-up- "(1..*)\nreviews\n{ordered, List}" Review : \t\t\t\t

Instructor *- "(1..*)\npresCourses\n{ordered, List}" Course : \t\t\t\t
Instructor *- "(1..*)\npastCourses\n{ordered, List}" Course : \t\t\t\t

Controller "1" -- "(1)\nui\n" UserUI : \t\t\t\t
Controller "1" -up- "(1..*)\ncurrCourse\n" Course : \t\t\t\t
UserUI.Listener "(0..1)\nlistener\n" -right- "1" CmdLineUI : \t\t\t\t
Controller "1" -- "(1..*)\ncourses\n{Map<String, Course>}" Course : \t\t\t\t

UserUI <|.-right-. CmdLineUI
UserUI.Listener <|.. Controller
@enduml
```

## Android Implementation Class Diagram
```plantuml
@startuml
'skinparam classAttributeIconSize 0
set namespaceSeparator none

package model {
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
    
    class Course{
        +department : String
        +courseCode : String
        +title : String
        +days : String
        +time : String
        +instructor : String
        +avgScore : float
 
        +getKey() : String
        +setAvgScore()
        +getReviews() : List<Review>
        +toString() : String
        +addReviews(header : String, score : int, message : String, tags : List<String>)
    }
    
    class User{
    +username : String 
    +password : String
    +school : String
    +userReviews : List<Review>
    
    +getUsername() : String
    +setUsername(newName : String) : String
    +getPassword() : String
    +setPassword(newPassword : String) : String
    +getSchool() : String
    +setSchool(newSchool : String) : String
    +getUserReviews() : List<Review>
    +addUserReview(header : String, score : int, message : String, tags : List<String>)
    +toString() : String
    }
    
    class Instructor{
        +name : String
    }
    
    class Admin{
        +listBannedWords : List<String>
    }
}

package controller {
    class Controller{
    
    }
}

package view {
    class MainUI {
    
    }
    class AddReviewFragment {
    
    }
}
@enduml
```