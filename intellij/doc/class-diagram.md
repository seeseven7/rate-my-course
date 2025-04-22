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
    +author : String
    +header : String
    +score : int
    +likes : int
    +flagged : boolean
    +message : String
    +tags : List<String>
    -serialVersionUID : long
 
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
        -serialVersionUID : long
 
        +getKey() : String
        +setAvgScore() : float
        +setAvgScore()
        +getReviews() : List<Review>
        +getInstructor() : String
        +getTitle() : String
        +toString() : String
        +addReviews(author : String, header : String, score : int, message : String, tags : List<String>)
    }
    
    class User{
    +username : String 
    +password : String
    -school : String
    
    +getUsername() : String
    +setUsername(newName : String) : String
    +getPassword() : String
    +setPassword(newPassword : String) : String
    +getSchool() : String
    +setSchool(newSchool : String) : String
    +addUserReview(course : Course, author : String, header : String, score : int, message : String, tags : List<String>)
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
        +onCreate(SavedInstanceState : Bundle)
    }
}

package view {
    class MainUI {
        -binding : ActivityMainBinding
        -fmanager : FragmentManager
        +MainUI(activity : factivity)
        +getRootView() : View
        +displayFragment(fragment : Fragment)
        
    }
    
    class AddReviewFragment {
        +AddReviewsFragment()
        +onCreateView(...): View
        +onViewCreated(...)
    }
    interface AddReviewUI {
        -binding : FragmentAddReviewBinding
        +setListener(listener : UI.Listener)
    }
    interface AddReviewUI.Listener{
        +onAddReview(header : String, score : int, message : String, tags : List<String>, ui : AddReviewUI )
        +onGoBackFromAddReview()
    }
    
    
    
    class DisplayCourseFragment {
        +DisplayCourseFragment()
        +onCreateView(...): View
        +onViewCreated(...)
    }
    interface DisplayCourseUI {
        -binding : FragmentDisplayCourseBinding
        +setListener(listener : UI.Listener)
    }
    interface DisplayCourseUI.Listener {
        +onCreateReview()
        +returnToSearch()
    }
    class DisplayCourseFragment.ReviewsAdapter {
        -reviews : List<Review> 
        +onCreateViewHolder(parent : ViewGroup, viewType : int) : ViewHolder
        +onBindViewHolder(holder : ViewHolder, position : int)
        +getItemCount()
    }
    class DisplayCourseFragment.ReviewsAdapter.ViewHolder {
        -reviewHeader : TextView 
        -private final TextView reviewScore
        -reviewBody : TextView
        -reviewTags : TextView
        -reviewLikes : TextView
        +viewHolder(itemView View))
        +bind(review : Review)
    }
    
    
    
    class DisplaySearchFragment {
        +DisplaySearchFragment()
        +onCreateView(...): View
        +onViewCreated(...)
    }
    interface DisplaySearchUI {
        -binding : FragmentDisplaySearchBinding
        +setListener(listener : UI.Listener)
        +displaySearchResults(results : List<Course> )
        +displayError(message : String)
        -performSmartSearch()
    }
    interface DisplaySearchUI.Listener {
        +onSearchByCourseCode(courseCode : String );
        +onSearchByDepartment(department : String);
        +onSearchByDepartmentAndNumber(deptAndNumber : String);
        +onCourseClickedExample(course : Course);
        +onUserProfileClicked();
    }
    class DisplaySearchFragment.SearchResultsAdapter {
        -courses : List<Course> 
        -OnCourseClickListener listener
        +onCreateViewHolder(parent : ViewGroup, viewType : int) : ViewHolder
        +onBindViewHolder(holder : ViewHolder, position : int)
        +getItemCount()
    }
    class DisplaySearchFragment.SearchResultsAdapter.ViewHolder {
        -courseCodeText : TextView
        -courseTitleText : TextView
        -instructorText : TextView
        +viewHolder(itemView View))
        +bind(review : Review)
    }
    
    
    
    class ViewUserProfileFragment {
        +ViewUserProfileFragment()
        +onCreateView(...): View
        +onViewCreated(...)
    }
    interface ViewUserProfileUI {
        -binding : FragmentViewUserProfileBinding
        -user_reviews : Map<Course, Review>
        +setListener(listener : UI.Listener)
    }
    interface ViewUserProfileUI.Listener {
        +onReturn()
    }
    class ViewUserProfileFragment.UserReviewsAdapter {
        -userReviews : Map<Course, Review>
        -courses : List<Course>
        -reviews : List<Reviews>
        +UserReviewsAdapter(userReviews : Map<Course, Review>
        +onCreateViewHolder(parent : ViewGroup, viewType : int) : ViewHolder
        +onBindViewHolder(holder : ViewHolder, position : int)
        +getItemCount()
    }
    class ViewUserProfileFragment.UserReviewsAdapter.ViewHolder {
        -courseKey : TextView
        -reviewHeader : TextView
        -reviewScore : TextView
        -reviewBody : TextView
        -reviewTags : TextView
        -reviewLikes : TextView
        +viewHolder(itemView View))
        +bind(course : Course, review : Review)
    }
}





Instructor *- "(1..*)\npresCourses\n{ordered, List}" Course : \t\t\t\t
Instructor *- "(1..*)\npastCourses\n{ordered, List}" Course : \t\t\t\t

Course "1" *-- "(1..*)\nreviews\n{ordered, List}" Review : \t\t\t\t

Controller "1" -- "(1..*)\ncurrCourse\n" Course : \t\t\t\t

Controller "1" -- "(1..*)\ncourses\n{Map<String, Course>}" Course : \t\t\t\t
Controller "1" -- "(1)\nmainUI\n" MainUI : \t\t\t\t

User "1" *-left- "(1..*)\nuserReviews\n{ordered, Map<Course, Review>}" Review : \t\t\t\t
User "1" *-- "(1..*)\nuserReviews\n{ordered, Map<Course, Review>}" Course : \t\t\t\t



AddReviewUI <|.-right-. AddReviewFragment
DisplayCourseUI <|.-up-. DisplayCourseFragment
DisplaySearchUI <|.-up-. DisplaySearchFragment
ViewUserProfileUI <|.-up-. ViewUserProfileFragment

DisplayCourseFragment.ReviewsAdapter.ViewHolder <|.-down-. DisplayCourseFragment.ReviewsAdapter
DisplaySearchFragment.SearchResultsAdapter.ViewHolder <|.-down-. DisplaySearchFragment.SearchResultsAdapter
ViewUserProfileFragment.UserReviewsAdapter.ViewHolder <|.-down-. ViewUserProfileFragment.UserReviewsAdapter

DisplayCourseFragment.ReviewsAdapter "(1)\nreviewsAdapter\n" -left- "1" DisplayCourseFragment : \t\t\t\t
DisplaySearchFragment.SearchResultsAdapter "(1)\nsearchResultsAdapter\n" -- "1" DisplaySearchFragment : \t\t\t\t
ViewUserProfileFragment.UserReviewsAdapter "(1)\nuserReviewsAdapter\n" -- "1" ViewUserProfileFragment : \t\t\t\t


AddReviewUI.Listener "(0..1)\nlistener\n" -down- "1" AddReviewFragment : \t\t\t\t
DisplayCourseUI.Listener "(0..1)\nlistener\n" -down- "1" DisplayCourseFragment : \t\t\t\t
DisplaySearchUI.Listener "(0..1)\nlistener\n" -down- "1" DisplaySearchFragment : \t\t\t\t
ViewUserProfileUI.Listener "(0..1)\nlistener\n" -down- "1" ViewUserProfileFragment : \t\t\t\t

AddReviewUI.Listener <|.-up-. Controller
DisplayCourseUI.Listener <|.-up. Controller
DisplaySearchUI.Listener <|.-up-. Controller
ViewUserProfileUI.Listener <|.-up-. Controller
@enduml
```