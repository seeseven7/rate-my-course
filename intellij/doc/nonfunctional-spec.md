# Non-Functional Specification
The **general non-functional requirements** of this application will be summarized in this document. 
Subject to changes as the project develops. We will be using the **(F)URPS+** model categories.

## Usability
1. Text will be easily visible from a reasonable distance () when taking into consideration the app's environment (mobile platforms).
2. Colors palettes associated with color blindness such as green and red, blue and purple, etc., will be avoided for accessibility.
3. Touch controls will be intuitive, not requiring any more than simple swipes and taps.
4. Menus will not be continuously nested as to avoid confusing navigation

## Reliability
1. Database will be updated every semester to keep relevancy.
2. If system is down, access to past reviews and course catalog will be available.

## Performance
1. Loading times and performance should not be an issue as software will not be using too many resources.

## Supportability
1. Internationalization of text will be limited, only affecting date and time.
   1. Implementation of a translation system could occur later in development.

## Implementation
1. Software will run on Android devices, including mobile devices, tablets, etc.
2. Software will be written through Java and its approach to Object-Oriented Programming.

## External Interfaces
1. Software will fetch data from college course catalogue website every semester for a usable database.
   1. For Vassar College specifically, data concerning course information will be pulled from Ask Banner