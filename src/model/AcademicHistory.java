package model;

import java.util.List;

/** The grades and the attendance of one student (built by AttendanceManager). */
public class AcademicHistory {

    private final Student student;
    private final List<Grade> grades;
    private final List<Attendance> attendanceRecords;

    public AcademicHistory(Student student, List<Grade> grades, List<Attendance> attendanceRecords) {
        this.student = student;
        this.grades = grades;
        this.attendanceRecords = attendanceRecords;
    }

    public double getAverageMark() {
        double sum = 0;
        for (Grade g : grades) {
            sum += g.getMark();
        }
        return grades.isEmpty() ? 0 : sum / grades.size();
    }

    public Student getStudent() { return student; }
    public List<Grade> getGrades() { return grades; }
    public List<Attendance> getAttendanceRecords() { return attendanceRecords; }
}
