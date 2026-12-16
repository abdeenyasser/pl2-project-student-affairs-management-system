package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Instructor extends User {

    private final List<String> courseCodes;   // the courses he teaches

    public Instructor(String id, String name, String email, String phone, String username, String password,
                      List<String> courseCodes) {
        super(id, name, email, phone, username, password, Role.INSTRUCTOR);
        this.courseCodes = new ArrayList<>(courseCodes);
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(ENTER_GRADES, RECORD_ATTENDANCE, VIEW_HISTORY, VIEW_REPORTS);
    }

    public void addCourse(String code) {
        if (!courseCodes.contains(code)) {
            courseCodes.add(code);
        }
    }

    public void removeCourse(String code) {
        courseCodes.remove(code);
    }

    public List<String> getCourseCodes() { return new ArrayList<>(courseCodes); }
}
