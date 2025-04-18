# Iteration Plan : Elaboration Iteration 1

## Implementation Priority
## 1. Search Function
* Essential for navigating the application
* Dictates user interaction with review, course, and professor information

## 2. Write Review
* Review class will be the core functionality of our application
* Establishes the framework for the remainder of the application functions
* Dictates core user interaction with internal systems

## 3. Review Feedback
* Adds additional functionality to core Review class
* Will be essential to filter reviews naturally
* Allows for surface level Administrator moderation


# Iteration Plan: Elaboration Iteration 2

## Implementation Priority
## 1. Migrate Current text based Structure to Android Based Structure
* The first priority is to implement the Search Function and all related methods into the android application. 
  This forms the basis of how users will navigate with the application, and is therefore of the uttermost importance.
* The second priority is to implement Write Review into the Android structure, as this allows for users to create reviews in the application.
* The third priority is to implement the review feedback systems into the Android application.

## 2. View User Profile
* This use-case allows for users to edit their user profiles
* Serves as a means of authenticating users of the application

## 3. Update Database
* Allows for the application to gather data about courses for each school
* The focus for this use-case implementation in the next iteration phase will be on scraping data from Ask Banner for Vassar users


# Iteration Plan: Construction

## Implementation Priority
## 1. Finalize Search Functions and Instructor/Section Split
* The basic functionality is present, thus adding more accessible
search methods is crucial to the next stage of development (instructor
search)
* The change to keeping track of a course from an instructor rather
than section will allow for users to see all the reviews for a course whose
different sections have the same instructor

## 2. Interactions with User Profile
* Authentication and creation of a User Profile will allow
for easy tracking of reviews made by a user, allowing for
deletion of a review from the profile

## 3. Database
* Full data persistence will be crucial to make the application
reach its full potential, with each course having its page
* Script for web-scraping from AskBanner will allow for an
updated database each semester with the available classes