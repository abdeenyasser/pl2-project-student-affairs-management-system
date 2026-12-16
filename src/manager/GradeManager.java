package manager;

import model.Course;
import model.Grade;
import model.Student;

import java.util.ArrayList;
import java.util.List;

public class GradeManager {

    private final List<Grade> grades = new ArrayList<>();

    /** Adds a grade. Only one grade per student per course is allowed. */
    public boolean addGrade(Grade g) {
        return findGrade(g.getStudent().getId(), g.getCourse().getCode()) == null && grades.add(g);
    }

    public boolean updateGrade(String studentId, String courseCode, double newMark) {
        Grade g = findGrade(studentId, courseCode);
        if (g == null) {
            return false;
        }
        g.setMark(newMark);
        return true;
    }

    /** Used by the GUI: updates the grade if it exists, otherwise adds it. */
    public void saveGrade(Student s, Course c, double mark) {
        if (!updateGrade(s.getId(), c.getCode(), mark)) {
            addGrade(new Grade(s.getId() + "-" + c.getCode(), s, c, mark));
        }
    }

    public Grade findGrade(String studentId, String courseCode) {
        for (Grade g : grades) {
            if (g.getStudent().getId().equals(studentId) && g.getCourse().getCode().equals(courseCode)) {
                return g;
            }
        }
        return null;
    }

    public List<Grade> getGradesByStudent(String studentId) {
        List<Grade> result = new ArrayList<>();
        for (Grade g : grades) {
            if (g.getStudent().getId().equals(studentId)) {
                result.add(g);
            }
        }
        return result;
    }

    public List<Grade> getGradesByCourse(String courseCode) {
        List<Grade> result = new ArrayList<>();
        for (Grade g : grades) {
            if (g.getCourse().getCode().equals(courseCode)) {
                result.add(g);
            }
        }
        return result;
    }

    /** Codes of the courses the student has passed (used for the prerequisites). */
    public List<String> getPassedCourseCodes(String studentId) {
        List<String> codes = new ArrayList<>();
        for (Grade g : getGradesByStudent(studentId)) {
            if (g.isPassed()) {
                codes.add(g.getCourse().getCode());
            }
        }
        return codes;
    }

    public double calculateCourseAverage(String courseCode) {
        List<Grade> list = getGradesByCourse(courseCode);
        double sum = 0;
        for (Grade g : list) {
            sum += g.getMark();
        }
        return list.isEmpty() ? 0 : sum / list.size();
    }

    public void removeByStudent(String studentId) {
        grades.removeIf(g -> g.getStudent().getId().equals(studentId));
    }

    public List<Grade> listGrades() {
        return new ArrayList<>(grades);
    }
}
