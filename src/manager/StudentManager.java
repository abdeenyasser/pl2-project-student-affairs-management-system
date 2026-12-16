package manager;

import model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private final List<Student> students = new ArrayList<>();
    private final UserManager userManager;   // students are also users (they can log in)

    public StudentManager(UserManager userManager) {
        this.userManager = userManager;
    }

    public boolean addStudent(Student s) {
        return userManager.addUser(s) && students.add(s);   // addUser checks the unique ID / username
    }

    public boolean updateStudent(Student edited) {
        return userManager.updateUser(edited);   // the same object is stored in both lists
    }

    public boolean deleteStudent(String id) {
        userManager.deleteUser(id);
        return students.removeIf(s -> s.getId().equals(id));
    }

    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    /** Search by ID or by part of the name. */
    public List<Student> searchByName(String query) {
        String q = query.toLowerCase();
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(q) || s.getId().toLowerCase().contains(q)) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> filterByLevel(int level) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getLevel() == level) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> filterByDepartment(String departmentId) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getDepartment() != null && s.getDepartment().getId().equals(departmentId)) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> filterByProgram(String programId) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getProgram() != null && s.getProgram().getId().equals(programId)) {
                result.add(s);
            }
        }
        return result;
    }
}
