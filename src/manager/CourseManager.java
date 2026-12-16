package manager;

import model.Course;
import model.Instructor;

import java.util.ArrayList;
import java.util.List;

public class CourseManager {

    private final List<Course> courses = new ArrayList<>();

    public boolean addCourse(Course c) {
        return findByCode(c.getCode()) == null && courses.add(c);
    }

    public boolean updateCourse(Course edited) {
        Course stored = findByCode(edited.getCode());
        if (stored == null) {
            return false;
        }
        stored.copyFrom(edited);
        return true;
    }

    public Course findByCode(String code) {
        for (Course c : courses) {
            if (c.getCode().equalsIgnoreCase(code)) {
                return c;
            }
        }
        return null;
    }

    /** Search by code or by part of the title. */
    public List<Course> searchCourse(String keyword) {
        String k = keyword.toLowerCase();
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCode().toLowerCase().contains(k) || c.getTitle().toLowerCase().contains(k)) {
                result.add(c);
            }
        }
        return result;
    }

    public List<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public List<Course> listCoursesByDepartment(String departmentId) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getDepartment() != null && c.getDepartment().getId().equals(departmentId)) {
                result.add(c);
            }
        }
        return result;
    }

    /** The courses taught by an instructor. */
    public List<Course> listCoursesOf(Instructor instructor) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (instructor.getCourseCodes().contains(c.getCode())) {
                result.add(c);
            }
        }
        return result;
    }
}
