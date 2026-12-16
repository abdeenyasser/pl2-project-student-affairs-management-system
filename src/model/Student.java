package model;

import java.util.Arrays;
import java.util.List;

public class Student extends User {

    private int level;
    private Department department;
    private Program program;

    public Student(String id, String name, String email, String phone, String username, String password,
                   int level, Department department, Program program) {
        super(id, name, email, phone, username, password, Role.STUDENT);
        this.level = level;
        this.department = department;
        this.program = program;
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(REGISTER_COURSES, VIEW_OWN_HISTORY);
    }

    @Override
    public void copyFrom(User other) {
        super.copyFrom(other);
        Student s = (Student) other;
        level = s.level;
        department = s.department;
        program = s.program;
    }

    public int getLevel() { return level; }
    public Department getDepartment() { return department; }
    public Program getProgram() { return program; }
}
