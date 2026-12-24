# Campus Club Manager

This is a simple Java program I built for Ascent Labs Task 3. It manages college club members and their roles (President, Treasurer, and Volunteer) using Object-Oriented Programming (OOP).

## What I Built

- Created 5 separate Java files: `Member.java`, `President.java`, `Treasurer.java`, `Volunteer.java`, and `CampusClubManager.java`.
- Created an abstract `Member` class with `name`, `id`, and `role` as `private final` fields, along with getter methods.
- Made `getWork()` an abstract method so each role can define its own responsibilities.
- Added default `approveBudget()` and `handleEvent()` methods in `Member` to handle actions that a role is not allowed to perform.
- Extended `Member` in `President`, `Treasurer`, and `Volunteer` using inheritance and `super()` constructors.
- Used method overriding to give each role its own permissions and behaviour.
- Implemented a budget approval limit for the Treasurer (Rs. 5000).
- Added validation in the Treasurer constructor to throw `IllegalArgumentException` if a negative budget limit is passed.
- Created four members using a `Member[]` array, used loops to display their details and run event checks for a Coding Workshop, and tested budget permissions for each role.

## Problems I Faced

- Initially, I thought about writing budget and event methods separately in every role class. This would have caused code duplication, so I used default methods in the parent `Member` class instead.
- I initially missed the negative budget limit validation in `Treasurer`. I later added a check using `if (limit < 0)`.
- VS Code showed red errors even on basic Java elements like `String` and `System`. This confused me at first, but I checked the program using `javac *.java` in CMD, and it compiled and ran successfully.

## What I Learned

- How abstract classes and `private final` fields work in Java.
- How inheritance allows different role classes to reuse a common parent class.
- How a single `Member[]` array can store different types of member objects.
- How polymorphism and method overriding allow each role to behave differently.
- Why input validation is important when handling values such as budget limits and approval amounts.

## Future Improvements

- Replace the fixed-size `Member[]` array with an `ArrayList` to manage members dynamically.
- Add user input using `Scanner` so members can be added while the program is running.

## How to Run

Open the project folder in CMD or a terminal and run:

```bash
javac *.java
java CampusClubManager
```

## Technologies Used

- Java (JDK)
- Object-Oriented Programming (Abstraction, Inheritance, Polymorphism, and Encapsulation)
- Arrays
- Basic Exception Handling

