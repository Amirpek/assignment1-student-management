import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amir Omarov", "26001", "Big Data"),
            new Student("Dias Karimov", "26002", "Computer Science"),
            new Student("Amina Sadykova", "26003", "Big Data"),
            new Student("Arman Isakov", "26004", "Cybersecurity"),
            new Student("Dana Aliyeva", "26005", "Software Engineering")
        };

        double[] gpas = {3.8, 3.2, 3.9, 2.9, 3.5};
        int[] credits = {45, 60, 30, 25, 50};
        Course course = new Course("Calculus II", "A. Nurkin", 6);

        System.out.println("Students");
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }

        System.out.println("\nCourse");
        System.out.println(course);
        System.out.printf(Locale.US, "Average GPA: %.2f%n", course.courseAverageGPA());
        Student highest = course.highestCreditStudent();
        System.out.println("Most credits: " + highest.getName() + " (" + highest.getCredits() + ")");

        System.out.println("\nStudent statistics");
        Student top = getTopStudent(students);
        System.out.println("Highest GPA: " + top.getName() + " (" + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student student : arr) {
            if (student == null) {
                continue;
            }
            if (top == null || student.getGpa() > top.getGpa()) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (Student student : arr) {
            if (student != null) {
                sum += student.getCredits();
            }
        }
        return sum;
    }
}
