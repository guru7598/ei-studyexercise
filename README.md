Exercise 2: Java Project Documentation
This repository contains two Java-based educational projects:

Virtual Classroom Manager – A console-based classroom management system.

Design Pattern Demo – A demonstration of behavioral, creational, and structural design patterns.

Both projects are implemented in Java and designed for learning object-oriented programming and software design principles.

1. Virtual Classroom Manager
A simple, interactive console application that simulates a virtual classroom environment where instructors can manage classrooms, students, and assignments.

Files
File	Purpose
VirtualClassroomManager.java	Singleton manager that controls all classrooms.
Classroom.java	Represents a classroom with students and assignments.
Student.java	Represents a student who can submit assignments.
Assignment.java	Represents an assignment with details.
Main.java	Entry point with a command-line interface.
Features
Add classrooms

Enroll students into classrooms

Schedule assignments

Submit assignments

List classrooms, students, and assignments

Usage
Run the program:

bash
javac src/Exercise2/*.java
java -cp src Exercise2.Main
Commands
Command	Description
addclassroom Math101	Creates a new classroom
addstudent S001 Math101	Enrolls student S001 in Math101
scheduleassignment Math101 Homework on Polynomials	Schedules an assignment
submitassignment S001 Math101 Homework on Polynomials	Submits assignment
listclassrooms	Lists all classrooms
liststudents Math101	Lists students in Math101
listassignments Math101	Lists assignments in Math101
exit	Quits the program
2. Design Pattern Demo
A menu-driven demonstration of six key software design patterns across three categories.

Folder Structure
text
DesignPatternDemo/
├── Behavioral/
│   ├── ObserverDemo.java     // Observer Pattern
│   └── StrategyDemo.java     // Strategy Pattern
├── Creational/
│   ├── SingletonDemo.java    // Singleton Pattern
│   └── FactoryDemo.java      // Factory Pattern
├── Structural/
│   ├── AdapterDemo.java      // Adapter Pattern
│   └── DecoratorDemo.java    // Decorator Pattern
└── Main.java                 // Menu-driven runner
Patterns Demonstrated
Pattern	Type	Use Case
Observer	Behavioral	Weather station notifying displays
Strategy	Behavioral	Payment methods (Credit Card, PayPal)
Singleton	Creational	Single database connection instance
Factory	Creational	Shape creation (Circle, Rectangle)
Adapter	Structural	Playing VLC files via MP3 player interface
Decorator	Structural	Adding milk/sugar to coffee dynamically
Usage
Compile and run:

bash
javac src/DesignPatternDemo/**/*.java
java -cp src DesignPatternDemo.Main
You’ll see a menu to select and run each pattern demo interactively.

How to Run (Both Projects)
Ensure your project structure is:

text
Exercise2/
├── src/
│   ├── Exercise2/
│   │   ├── VirtualClassroomManager.java
│   │   ├── Classroom.java
│   │   ├── Student.java
│   │   ├── Assignment.java
│   │   └── Main.java
│   └── DesignPatternDemo/
│       ├── Behavioral/
│       ├── Creational/
│       ├── Structural/
│       └── Main.java
Then compile and run either Exercise2.Main or DesignPatternDemo.Main as needed.

License
This project is for educational use. Feel free to modify and extend.

Created with ❤️ for learning Java, OOP, and design patterns.
[Your Name] – October 2025
