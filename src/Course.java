public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive.");
        }

        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid student index: " + index);
        }
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;

        // Empty seats should not lower the average.
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student == null) {
                continue;
            }
            if (highest == null || student.getCredits() > highest.getCredits()) {
                highest = student;
            }
        }
        return highest;
    }

    @Override
    public String toString() {
        return courseName + " | Instructor: " + instructor + " | Capacity: " + students.length;
    }
}
