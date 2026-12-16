package manager;

import model.Department;
import model.Program;

import java.util.ArrayList;
import java.util.List;

/** Manages departments and the programs inside them. */
public class DepartmentManager {

    private final List<Department> departments = new ArrayList<>();

    public boolean addDepartment(Department d) {
        return findDepartmentById(d.getId()) == null && departments.add(d);
    }

    public boolean updateDepartment(Department edited) {
        Department stored = findDepartmentById(edited.getId());
        if (stored == null) {
            return false;
        }
        stored.setName(edited.getName());
        return true;
    }

    public boolean deleteDepartment(String id) {
        return departments.removeIf(d -> d.getId().equals(id));
    }

    public Department findDepartmentById(String id) {
        for (Department d : departments) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }

    public List<Department> listDepartments() {
        return new ArrayList<>(departments);
    }

    public boolean addProgram(String departmentId, Program p) {
        Department d = findDepartmentById(departmentId);
        if (d == null || findProgramById(p.getId()) != null) {
            return false;   // program IDs are unique in the whole system
        }
        d.addProgram(p);
        return true;
    }

    public boolean removeProgram(String departmentId, String programId) {
        Department d = findDepartmentById(departmentId);
        return d != null && d.removeProgram(programId);
    }

    public List<Program> listAllPrograms() {
        List<Program> all = new ArrayList<>();
        for (Department d : departments) {
            all.addAll(d.getPrograms());
        }
        return all;
    }

    public Program findProgramById(String programId) {
        for (Department d : departments) {
            if (d.findProgram(programId) != null) {
                return d.findProgram(programId);
            }
        }
        return null;
    }
}
