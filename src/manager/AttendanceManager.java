package manager;

import model.AcademicHistory;
import model.Attendance;
import model.Course;
import model.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AttendanceManager {

    private final List<Attendance> records = new ArrayList<>();
    private final GradeManager gradeManager;   // needed to build the academic history

    public AttendanceManager(GradeManager gradeManager) {
        this.gradeManager = gradeManager;
    }

    /** Saves the attendance of one student on one date (replaces the old record of that day). */
    public void recordAttendance(Student student, Course course, LocalDate date, boolean present) {
        Attendance old = find(student.getId(), course.getCode(), date);
        if (old != null) {
            old.setPresent(present);
        } else {
            records.add(new Attendance(student.getId() + "-" + course.getCode() + "-" + date,
                    student, course, date, present));
        }
    }

    public Attendance find(String studentId, String courseCode, LocalDate date) {
        for (Attendance a : records) {
            if (a.getStudent().getId().equals(studentId) && a.getCourse().getCode().equals(courseCode)
                    && a.getDate().equals(date)) {
                return a;
            }
        }
        return null;
    }

    public List<Attendance> getAttendanceByStudent(String studentId) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance a : records) {
            if (a.getStudent().getId().equals(studentId)) {
                result.add(a);
            }
        }
        return result;
    }

    public List<Attendance> getAttendanceByCourse(String courseCode) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance a : records) {
            if (a.getCourse().getCode().equals(courseCode)) {
                result.add(a);
            }
        }
        return result;
    }

    /** Percentage (0-100) of the classes of a course that the student attended. */
    public double getStudentAttendancePercent(String studentId, String courseCode) {
        List<Attendance> list = new ArrayList<>();
        for (Attendance a : getAttendanceByStudent(studentId)) {
            if (a.getCourse().getCode().equals(courseCode)) {
                list.add(a);
            }
        }
        return percent(list);
    }

    /** Overall attendance percentage of a course. */
    public double getCourseAttendanceSummary(String courseCode) {
        return percent(getAttendanceByCourse(courseCode));
    }

    private double percent(List<Attendance> list) {
        int present = 0;
        for (Attendance a : list) {
            if (a.isPresent()) {
                present++;
            }
        }
        return list.isEmpty() ? 0 : 100.0 * present / list.size();
    }

    public AcademicHistory buildAcademicHistory(Student student) {
        return new AcademicHistory(student, gradeManager.getGradesByStudent(student.getId()),
                getAttendanceByStudent(student.getId()));
    }

    /** Used only when loading from the file. */
    public void addLoaded(Attendance a) {
        records.add(a);
    }

    public void removeByStudent(String studentId) {
        records.removeIf(a -> a.getStudent().getId().equals(studentId));
    }

    public List<Attendance> listAttendance() {
        return new ArrayList<>(records);
    }
}
