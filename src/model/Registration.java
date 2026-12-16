package model;

public class Registration {

    private final String id;
    private final Student student;
    private final Course course;
    private final String semester;

    public Registration(String id, Student student, Course course, String semester) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.semester = semester;
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public String getSemester() { return semester; }
}
