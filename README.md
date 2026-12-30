# Campus Club Manager

This is my Task 3 project for the Ascent Labs Java Internship. I made a simple Campus Club Manager program using Java. It is used to add club members and check their roles and permissions.

## What I Built

- Created 5 Java files: `Member.java`, `President.java`, `Treasurer.java`, `Volunteer.java`, and `CampusClubManager.java`.
- Created an abstract `Member` class with name, ID, and role.
- Created three roles: President, Treasurer, and Volunteer.
- Used inheritance to connect all three role classes with the Member class.
- Used method overriding to give each role different work and permissions.
- Added budget approval functionality for the President and Treasurer.
- Added a budget limit for the Treasurer.
- Used `ArrayList` to store member details.
- Used `Scanner` to take information from the user.
- Added a menu using switch-case to select the member's role.
- Used loops to display member details and check budget and event permissions.

## Problems I Faced

- Deciding which methods should be common in the `Member` class and which should be specific to each role.
- Managing budget approval so that the President and Treasurer follow different rules.
- Making sure invalid role choices and negative budget limits are handled properly.

## What I Learned

- I learned how abstract classes work in Java.
- I understood how inheritance helps to reuse code.
- I learned how method overriding works.
- I understood how polymorphism allows different objects to perform different actions.
- I learned how to use `ArrayList` to store multiple members.
- I also learned how to take user input using Scanner.

## How to Run

Make sure Java JDK is installed.

Open the project folder in CMD or terminal and run:

```bash
javac *.java
java CampusClubManager
```

## Technologies Used

- Java (JDK 21)
- OOP Concepts
- ArrayList
- Scanner
- Switch-case
- Loops
