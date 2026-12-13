import java.util.Locale;

public final class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        gpa = 0.0;
        credits = 0;
    }

    private static String requiredText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requiredText(name, "Name");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = requiredText(id, "ID");
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = requiredText(major, "Major");
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (!Double.isFinite(gpa) || gpa < 0 || gpa > 4) {
            throw new IllegalArgumentException("GPA must be between 0 and 4.");
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Cannot add negative credits.");
        }
        setCredits(credits + c);
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s | %s | %s | GPA: %.2f | Credits: %d",
                id, name, major, gpa, credits);
    }
}
