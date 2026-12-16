import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[5];

        students[0] = new Student("Amir Omarov", "26001", "Big Data");
        students[0].updateGPA(3.8);
        students[0].addCredits(45);

        students[1] = new Student("Dias Karimov", "26002", "Computer Science");
        students[1].updateGPA(3.2);
        students[1].addCredits(60);

        students[2] = new Student("Amina Sadykova", "26003", "Big Data");
        students[2].updateGPA(3.9);
        students[2].addCredits(30);

        students[3] = new Student("Arman Isakov", "26004", "Cybersecurity");
        students[3].updateGPA(2.9);
        students[3].addCredits(25);

        students[4] = new Student("Dana Aliyeva", "26005", "Software Engineering");
        students[4].updateGPA(3.5);
        students[4].addCredits(50);

        Course course = new Course("Calculus II", "A. Nurkin", 6);

        System.out.println("Students");
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }

        System.out.println("\nCourse");
        System.out.println(course);
        System.out.printf(Locale.US, "Average GPA: %.2f%n", course.courseAverageGPA());
        Student mostCredits = course.highestCreditStudent();
        System.out.println("Most credits: " + mostCredits.getName() + " (" + mostCredits.getCredits() + ")");

        System.out.println("\nStudent statistics");
        Student topStudent = getTopStudent(students);
        System.out.println("Highest GPA: " + topStudent.getName() + " (" + topStudent.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student topStudent = null;
        for (Student student : arr) {
            if (student == null) continue;
            if (topStudent == null || student.getGpa() > topStudent.getGpa()) {
                topStudent = student;
            }
        }
        return topStudent;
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
