package model;

import java.util.ArrayList;
import java.util.List;

public class Course {

    private final String code;
    private String title;
    private Department department;
    private int capacity;
    private List<String> prerequisites;   // codes of the required courses

    public Course(String code, String title, Department department, int capacity, List<String> prerequisites) {
        this.code = code;
        this.title = title;
        this.department = department;
        this.capacity = capacity;
        this.prerequisites = new ArrayList<>(prerequisites);
    }

    public boolean hasAvailableCapacity(int enrolled) {
        return enrolled < capacity;
    }

    /** True if every prerequisite is in the list of passed courses. */
    public boolean hasPrerequisites(List<String> passed) {
        return passed.containsAll(prerequisites);
    }

    /** Copies the editable data of another course (the code stays the same). */
    public void copyFrom(Course other) {
        title = other.title;
        department = other.department;
        capacity = other.capacity;
        prerequisites = other.getPrerequisites();
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public Department getDepartment() { return department; }
    public int getCapacity() { return capacity; }
    public List<String> getPrerequisites() { return new ArrayList<>(prerequisites); }

    @Override
    public String toString() {
        return code + " - " + title;
    }
}
