
# Rate My Course - Vision document 

## 1. Introduction

We envision a mobile application that will allow students to obtain a better grasp of the classes they wish to take, through a system of reviews moderated by students, filters, and administrators.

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



## Use case diagram

```plantuml
skin rose

' human actors
actor "Administrator" as admin
actor "Cashier" as cashier

' system actors
actor "Accounting system" <<system>> as accountingSystem
actor "Inventory system" <<system>> as inventorySystem

' list all use cases in package
package NextGenPOS{
    usecase "Authenticate" as authenticate
    usecase "Start admin session" as administerSystem
    usecase "Start cashier session" as startCashierSession
    
    usecase "Manage users" as manageUsers
    usecase "Configure settings" as configureSettings
    usecase "Process sale" as processSale
    usecase "Process return" as processReturn
    usecase "Look up item" as lookUpItem
}

' list relationships between actors and use cases
admin --> administerSystem
cashier --> startCashierSession

startCashierSession --> authenticate : <<includes>>
administerSystem --> authenticate : <<includes>>
administerSystem <|-- manageUsers : <<extends>>
administerSystem <|-- configureSettings : <<extends>>

processSale -right-|> lookUpItem : <<extends>>
processReturn -left-|> lookUpItem : <<extends>>

startCashierSession <|-- processSale : <<extends>>
startCashierSession <|-- processReturn : <<extends>>

' system actors
processSale --> accountingSystem
processSale --> inventorySystem
processReturn --> accountingSystem
processReturn --> inventorySystem
```