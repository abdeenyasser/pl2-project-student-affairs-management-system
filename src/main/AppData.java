package main;

import io.FileManager;
import manager.*;

/** Holds all the managers in one place so the GUI can share them, and loads / saves the files. */
public class AppData {

    private final FileManager files = new FileManager();
    public final UserManager users = new UserManager();
    public final DepartmentManager departments = new DepartmentManager();
    public final StudentManager students = new StudentManager(users);
    public final CourseManager courses = new CourseManager();
    public final GradeManager grades = new GradeManager();
    public final RegistrationManager registrations = new RegistrationManager(grades);
    public final AttendanceManager attendance = new AttendanceManager(grades);

    /** The order matters: an object must be loaded before the objects that point to it. */
    public void load() {
        files.loadDepartments(departments);
        files.loadUsers(users);
        files.loadStudents(students, departments);
        files.loadCourses(courses, departments);
        files.loadRegistrations(registrations, students, courses);
        files.loadGrades(grades, students, courses);
        files.loadAttendance(attendance, students, courses);
    }

    public void save() {
        files.saveDepartments(departments);
        files.saveUsers(users);
        files.saveStudents(students);
        files.saveCourses(courses);
        files.saveRegistrations(registrations);
        files.saveGrades(grades);
        files.saveAttendance(attendance);
    }
}
