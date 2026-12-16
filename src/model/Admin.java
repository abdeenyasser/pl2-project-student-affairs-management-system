package model;

import java.util.Arrays;
import java.util.List;

public class Admin extends User {

    public Admin(String id, String name, String email, String phone, String username, String password) {
        super(id, name, email, phone, username, password, Role.ADMIN);
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(MANAGE_STUDENTS, MANAGE_DEPARTMENTS, MANAGE_COURSES, REGISTER_COURSES,
                VIEW_HISTORY, VIEW_REPORTS);
    }
}
