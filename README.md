 Student Management System

This Java program prints the records of five Calculus II students. It uses loops to find who has the highest GPA and who has earned the most credits.

## Classes

 **Student** takes a name, ID and major. GPA and credits start at zero. Getters and setters control access to the private fields. `updateGPA` replaces the GPA, `addCredits` adds to the current total and `isHonors` checks for a GPA of 3.5 or higher.
 **Course** stores the course name, instructor and an array of students. This is where the program uses composition. It adds students by index, calculates the average GPA and finds the student with the most credits.
 **Main** creates the students, adds them to the course and prints the results, including the honors count and total credits.

## Run

Install a JDK and run these commands from the project folder.

```sh
cd src
javac *.java
java Main
```

## Output

![Student records](docs/screenshots/students.png)

![Course statistics](docs/screenshots/results.png)

## Reflection

## Reflection

In this assignment I learned how to create classes and work with arrays of objects in Java. The hardest part for me was calculating the average GPA because some places in the array could be empty.

I also understood why we use private fields and getters and setters. They help prevent incorrect values like negative credits or a GPA higher than 4.
