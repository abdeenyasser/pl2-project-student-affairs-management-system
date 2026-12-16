package model;

import java.time.LocalDate;

public class Attendance {

    private final String id;
    private final Student student;
    private final Course course;
    private final LocalDate date;
    private boolean present;

    public Attendance(String id, Student student, Course course, LocalDate date, boolean present) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.date = date;
        this.present = present;
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDate getDate() { return date; }
    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }
}
