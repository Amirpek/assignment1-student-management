# Student Management System

## Overview

This Java program uses classes, arrays and loops to keep track of five students in Calculus II. It prints their records and compares their GPAs and credits.

## Classes

**Student** has five private fields. The constructor takes the name, ID and major. GPA and credits start at zero. Getters return the values and setters check new data. `updateGPA()` sets the GPA on a 4.0 scale, `addCredits()` increases the credit count and `isHonors()` checks if the GPA is at least 3.5. `toString()` returns one line per student.

**Course** stores the course name and instructor. Its constructor creates a `Student[]` of the requested size. This is an example of composition. `addStudent()` fills a seat by index. `courseAverageGPA()` and `highestCreditStudent()` skip empty seats. `toString()` returns the course details.

**Main** creates the students and adds them to the course. It uses three static methods to find the highest GPA, count honors students and add up credits.

## How to run

With a JDK installed, run these commands from the project folder.

```sh
cd src
javac *.java
java Main
```

## Output

![Student records](docs/screenshots/students.png)

![Course results and student statistics](docs/screenshots/results.png)

## Reflection

The tricky part was calculating the average. The course has six seats but only five students. Dividing by the array length gives 2.88 instead of 3.46. Counting only the filled seats fixed that problem.

This example helped me understand encapsulation. Both `setGpa()` and `updateGPA()` change the GPA, but only the setter needs to check the range. The rest of the program can use either method without repeating the check.
