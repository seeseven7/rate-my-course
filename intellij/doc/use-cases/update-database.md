# Use case name: Update Database

## 1. Primary actor and goals
__Administrator__: wants the app to run efficiently and for Course information to be up to date. 

## 2. Other stakeholders and their goals
* __School Administrators__: want the app to not interfere in existing systems for registration purposes. Do not want app to add information to Course Catalogue Databases.

## 3. Preconditions
* Pre-registration for the school is beginning
* Outside System Course Catalogue is updated for the following semester classes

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
while (Is App data updated with new information?) is (No)
  :Retrieve first item;
  :Compare with existing App information;
  if (Is Course information different?) then (Yes)
    if (Is Instructors different?) then (Yes)
      :Update Instructors information on file;
      :Save Instructor information for future use;
    else (No)
    endif
    :Update app information with retrieved information;
  else (No)
  endif
  :Iterate through copied information;
endwhile(Yes)
:App information up to date;
:Servers restored to functionality;
stop

@enduml
```