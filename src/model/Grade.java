package model;

public class Grade {

    public static final double PASS_MARK = 50;

    private final String id;
    private final Student student;
    private final Course course;
    private double mark;

    public Grade(String id, Student student, Course course, double mark) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.mark = mark;
    }

    public boolean isPassed() {
        return mark >= PASS_MARK;
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public double getMark() { return mark; }
    public void setMark(double mark) { this.mark = mark; }
}
