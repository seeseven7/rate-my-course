# Use case name: Update Database

## 1. Primary actor and goals
__Administrator__: wants the app to run efficiently and for Course information to be up to date. 

## 2. Other stakeholders and their goals
* __School Administrators__: want the app to not interfere in existing systems for registration purposes. Do not want app to add information to Course Catalogue Databases.

## 3. Preconditions
* Pre-registration for the school is beginning
* Outside System Course Catalogue is updated for the following semester classes
* Administrator has been identified and authenticated

## 4. Postconditions
* Information from Course Catalogues are successfully transcribed and formatted

## 5. Workflow

```plantuml
@startuml

skin rose

title Update Database (casual level)

'define the lanes
|#application|Administrator|
|#implementation|Application|
|#technology|Outside System|

|Administrator|
start
:Begins App Update;

|Application|
:Notify online users of Update;
:Shut down servers for maintenance;

|Outside System|
:Access Course Catalogues;
:Retrieves required Information;

|Application|
:Copy information to databases;
while (Iterate through (Course Code, Instructor) pair information)
  :Compare with existing App information;
  if (Is (Course Code, Instructor) pair up to date?) then (Yes)
    :Update app information with retrieved information;
  else (No)
  endif
endwhile(Completed)
:App information up to date;
:Servers restored to functionality;
stop

@enduml
```