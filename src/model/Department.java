package model;

import java.util.ArrayList;
import java.util.List;

public class Department {

    private final String id;
    private String name;
    private final List<Program> programs = new ArrayList<>();   // a department contains programs

    public Department(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addProgram(Program program) {
        programs.add(program);
        program.setDepartment(this);
    }

    public boolean removeProgram(String programId) {
        return programs.removeIf(p -> p.getId().equals(programId));
    }

    public Program findProgram(String programId) {
        for (Program p : programs) {
            if (p.getId().equals(programId)) {
                return p;
            }
        }
        return null;
    }

    public List<Program> getPrograms() { return new ArrayList<>(programs); }
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
