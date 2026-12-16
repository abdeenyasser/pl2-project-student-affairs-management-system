package manager;

import model.Course;
import model.Registration;
import model.Student;

import java.util.ArrayList;
import java.util.List;

public class RegistrationManager {

    /** Returned by registerCourse() when everything is fine. */
    public static final String OK = "OK";

    private final List<Registration> registrations = new ArrayList<>();
    private final GradeManager gradeManager;   // needed to know which courses the student passed

    public RegistrationManager(GradeManager gradeManager) {
        this.gradeManager = gradeManager;
    }

    /** Returns OK, or a message that explains why the registration was refused. */
    public String registerCourse(Student student, Course course, String semester) {
        if (student == null || course == null || semester.isEmpty()) {
            return "Please choose a student and a course, and enter the semester.";
        }
        if (isRegistered(student.getId(), course.getCode())) {
            return "The student is already registered in this course.";
        }
        if (!validatePrerequisites(student, course)) {
            return "Prerequisites not completed: " + String.join(", ", course.getPrerequisites());
        }
        if (!validateCapacity(course)) {
            return "The course is full (capacity " + course.getCapacity() + ").";
        }
        registrations.add(new Registration(student.getId() + "-" + course.getCode() + "-" + semester,
                student, course, semester));
        return OK;
    }

    public boolean dropCourse(String studentId, String courseCode) {
        return registrations.removeIf(r -> r.getStudent().getId().equals(studentId)
                && r.getCourse().getCode().equals(courseCode));
    }

    public boolean validatePrerequisites(Student student, Course course) {
        return course.hasPrerequisites(gradeManager.getPassedCourseCodes(student.getId()));
    }

    public boolean validateCapacity(Course course) {
        return course.hasAvailableCapacity(getCourseRegistrations(course.getCode()).size());
    }

    public boolean isRegistered(String studentId, String courseCode) {
        for (Registration r : getStudentCourses(studentId)) {
            if (r.getCourse().getCode().equals(courseCode)) {
                return true;
            }
        }
        return false;
    }

    public List<Registration> getStudentCourses(String studentId) {
        List<Registration> result = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getStudent().getId().equals(studentId)) {
                result.add(r);
            }
        }
        return result;
    }

    public List<Registration> getCourseRegistrations(String courseCode) {
        List<Registration> result = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getCourse().getCode().equals(courseCode)) {
                result.add(r);
            }
        }
        return result;
    }

    /** Used only when loading from the file (no validation). */
    public void addLoaded(Registration r) {
        registrations.add(r);
    }

    public void removeByStudent(String studentId) {
        registrations.removeIf(r -> r.getStudent().getId().equals(studentId));
    }

    public List<Registration> listRegistrations() {
        return new ArrayList<>(registrations);
    }
}
