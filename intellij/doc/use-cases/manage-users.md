# Use case name: Manage Users

## 1. Primary actor and goals
__Administrator__: wants the app to run efficiently and for Course information to be up to date.

## 2. Other stakeholders and their goals
* __Student__: want the app to be accessible and streamlined. Want the app to remember them so logging in is quick.

## 3. Preconditions
* Student has accessed the app once before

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
|#application|Administrator|
|#implementation|Application|

|Administrator|
start
:Navigates to User Information;
|Application|
:Access User Database;

if (Create User?) then (Yes)
  :Create New User Id;
  :Process New User;
  |Administrator|
  if (Admin continue?) then (No)
    :Admin exit application;
    stop
  else (Yes)
  endif
else (No)
endif

|Application|
switch (User Search Method)
 case (User List)
  :Navigate List;
  :Select Desired User;
 case (By Review)
  :Search by __Course__;
  :Select Instructor;
  :Select Review;
 case (By User Id)
  while (Search by unique __User Id__) is (Invalid)
    :Send message //User Id invalid//;
  endwhile(Valid)
endswitch

:Enter User Profile;

if (Desired Action?) then (Delete User)
  :Admin Deletes User;
else (Edit User Profile)
  :Admin makes changes;
  :Confirms changes;
  :User information updated;
endif
:Admin exit User Profile;
:Return to User Database;

stop
@enduml
```