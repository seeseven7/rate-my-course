# Use case name: View User Profile

## 1. Primary actor and goals
__Student__: Wishes to view their account information, and make changes to the profile.

## 2. Other stakeholders and their goals
* __Administrator__: Want to ensure User Profiles are up-to-date, and that the users can access their profile settings and information.

## 3. Preconditions
* Student has logged on to the application before, and has made an account

## 4. Postconditions
* Student successfully views their profile
* User is able to delete their account AND
* User is able to edit account information like school data AND
* User is able to access their Reviews made

## 5. Workflow

```plantuml
@startuml

skin rose

title View User Profile (casual level)

'define the lanes
|#application|Student|
|#implementation|Application|

start

|Application|
:Access User Profile;
:Display User information;

|Student|
if (Edit Profile) then (Yes)
  |Application|
  :Select __Edit Profile__;

  switch (Desired Action)
    case()
      :Change Screen Name;
    case ()
      :Delete Profile;
    case ()
      :Change School;
    case ()
      :Change User Data;
  endswitch
  :Display Profile Changes;
else (No)
endif
:Access Review List;

switch (Select Review)
  case ()
    :Delete Review;
  case ()
    :Edit Review;
endswitch
:Display Confirmation Message;
:Institute Changes;

:Return to Profile Overview;
:Exit Profile Menu;
stop
@enduml
```

## Sequence Diagram in Android : View User Profile

```plantuml
@startuml
mainframe sd: WriteReview
actor User as student

participant "UserProfileButton : Button" as profileButton
participant "return : Button" as returnButton
participant "userInformation : TextInputEditText" as fields

participant " : DisplaySearchFragment" as search
participant " : ViewUserProfileFragment" as display
participant "listener : Listener" as listener
participant "user : User" as user
participant "review : Review" as review

student -> profileButton : Click __User Profile Button__
profileButton -> search : Profile Button clicked
search -> listener : onUserProfileClicked()
listener -> display ** : onUserProfileClicked()
display -> student : Show User Profile


alt Change Username
    student -> fields : Change __Username__ field
    fields -> display : Username field changed
    display -> listener : onChangeUsername(newUsername)
    listener -> user : onChangeUsername(newUsername)
    listener -> display : updateUserProfile()
    display -> student : Show updated user profile
    
    
else Change Password
    student -> fields : Change __Password__ field
    fields -> display : Password field changed
    display -> listener : onChangePassword(newPassword)
    listener -> user : onChangePassword(newPassword)

    listener -> display : updateUserProfile()
    display -> student : Show updated user profile
    
else Change School
    student -> fields : Change __School__ field
    fields -> display : School field changed
    display -> listener : onChangeSchool(newSchool)
    listener -> user : onChangeSchool(newSchool)
    listener -> display : updateUserProfile()
    display -> student : Show updated user profile
end

student -> returnButton : Click __Return Button__
returnButton -> display : Return button clicked
display -> listener : onReturn()
listener -> search : Return to Search Menu
@enduml
```