
# Rate My Course - Vision document 

## 1. Introduction

We envision a mobile application that will allow students to obtain a better grasp of the classes they wish to take, through a system of reviews moderated by students, filters, and administrators. This application is fully intended to apply to any College in the United States of America.

## 2. Business case
Our RateMyCourse application addresses student needs that other programs do not:
1. It can create a clear distinction between courses taught between different professors, and the quality therein.
2. It provides superior usability and customer satisfaction through clear and concise search functions.
3. It offers easy accessibility to obtain information about available courses.

## 3. Key functionality
- Students can create reviews
- Students can read other student reviews
- Students can rate, report, or flag reviews
- Students can filter review searches using tag system or instructors

## 4. Stakeholder goals summary
- **Student**: create, read, rate, etc. reviews 
- **Administrator**: manage users, configure system
- **Instructor**: receive feedback on teaching, ensure reviews are not fake or made maliciously



## Use case diagram

```plantuml
@startuml
skin rose

' human actors
actor "Administrator" as admin
actor "Student" as student

' system actors
actor "College Course Catalogue" <<system>> as courseCatalogue
actor "Update Database" <<script>> as updateDatabase

' list all use cases in package
package RateMyCourse{
    usecase "Start admin session" as administerSystem
    usecase "Start student session" as startStudentSession
    
    usecase "Write review" as writeReview
    usecase "Review feedback" as reviewFeedback
    usecase "Manage reviews" as deleteReview
    usecase "Manage users" as manageUsers
    usecase "Search function" as searchFunction
}

' list relationships between actors and use cases
admin --> administerSystem
student --> startStudentSession

administerSystem <|-- manageUsers : <<extends>>
administerSystem <|-- deleteReview : <<extends>>


startStudentSession <|-- searchFunction : <<extends>>
searchFunction <|-- reviewFeedback : <<extends>>
searchFunction <|-- writeReview : <<extends>>


' system actors
updateDatabase <-- searchFunction
courseCatalogue --> updateDatabase
@enduml
```