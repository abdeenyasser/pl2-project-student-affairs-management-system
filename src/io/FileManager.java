package io;

import manager.*;
import model.*;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Saves and loads everything in text files inside the "data" folder.
 * One line = one record, the fields are separated by "|".
 * Related objects are saved as IDs, and the load methods reconnect them to the real objects.
 */
public class FileManager {

    private static final String FOLDER = "data";

    // ---------- helpers ----------
    private List<String[]> read(String file) {
        List<String[]> rows = new ArrayList<>();
        Path path = Paths.get(FOLDER, file);
        try {
            if (Files.exists(path)) {
                for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                    if (!line.trim().isEmpty() && !line.startsWith("#")) {
                        rows.add(line.split("\\|", -1));   // -1 keeps the empty fields
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return rows;
    }

    private void write(String file, List<String> lines) {
        try {
            Files.createDirectories(Paths.get(FOLDER));
            Files.write(Paths.get(FOLDER, file), lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Joins the fields of one record with "|". */
    private String line(Object... fields) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            sb.append(i == 0 ? "" : "|").append(fields[i] == null ? "" : fields[i].toString().replace("|", "/"));
        }
        return sb.toString();
    }

    private List<String> codes(String text) {
        return text.isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(text.split(",")));
    }

    // ---------- departments + programs ----------
    public void saveDepartments(DepartmentManager dm) {
        List<String> departments = new ArrayList<>();
        List<String> programs = new ArrayList<>();
        for (Department d : dm.listDepartments()) {
            departments.add(line(d.getId(), d.getName()));
            for (Program p : d.getPrograms()) {
                programs.add(line(p.getId(), p.getName(), d.getId()));
            }
        }
        write("departments.csv", departments);
        write("programs.csv", programs);
    }

    public void loadDepartments(DepartmentManager dm) {
        for (String[] a : read("departments.csv")) {
            dm.addDepartment(new Department(a[0], a[1]));
        }
        for (String[] a : read("programs.csv")) {
            dm.addProgram(a[2], new Program(a[0], a[1], null));
        }
    }

    // ---------- users (admins + instructors) ----------
    public void saveUsers(UserManager um) {
        List<String> lines = new ArrayList<>();
        for (User u : um.listUsers()) {
            if (u instanceof Admin) {
                lines.add(line(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getUsername(), u.getPassword(), u.getRole(), ""));
            } else if (u instanceof Instructor) {
                lines.add(line(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getUsername(), u.getPassword(), u.getRole(),
                        String.join(",", ((Instructor) u).getCourseCodes())));
            }
        }
        write("users.csv", lines);
    }

    public void loadUsers(UserManager um) {
        for (String[] a : read("users.csv")) {
            if (Role.valueOf(a[6]) == Role.ADMIN) {
                um.addUser(new Admin(a[0], a[1], a[2], a[3], a[4], a[5]));
            } else {
                um.addUser(new Instructor(a[0], a[1], a[2], a[3], a[4], a[5], codes(a[7])));
            }
        }
    }

    // ---------- students ----------
    public void saveStudents(StudentManager sm) {
        List<String> lines = new ArrayList<>();
        for (Student s : sm.listStudents()) {
            lines.add(line(s.getId(), s.getName(), s.getEmail(), s.getPhone(), s.getUsername(), s.getPassword(),
                    s.getLevel(), s.getDepartment() == null ? "" : s.getDepartment().getId(),
                    s.getProgram() == null ? "" : s.getProgram().getId()));
        }
        write("students.csv", lines);
    }

    public void loadStudents(StudentManager sm, DepartmentManager dm) {
        for (String[] a : read("students.csv")) {
            sm.addStudent(new Student(a[0], a[1], a[2], a[3], a[4], a[5], Integer.parseInt(a[6]),
                    dm.findDepartmentById(a[7]), dm.findProgramById(a[8])));
        }
    }

    // ---------- courses ----------
    public void saveCourses(CourseManager cm) {
        List<String> lines = new ArrayList<>();
        for (Course c : cm.listCourses()) {
            lines.add(line(c.getCode(), c.getTitle(), c.getDepartment() == null ? "" : c.getDepartment().getId(),
                    c.getCapacity(), String.join(",", c.getPrerequisites())));
        }
        write("courses.csv", lines);
    }

    public void loadCourses(CourseManager cm, DepartmentManager dm) {
        for (String[] a : read("courses.csv")) {
            cm.addCourse(new Course(a[0], a[1], dm.findDepartmentById(a[2]), Integer.parseInt(a[3]), codes(a[4])));
        }
    }

    // ---------- registrations ----------
    public void saveRegistrations(RegistrationManager rm) {
        List<String> lines = new ArrayList<>();
        for (Registration r : rm.listRegistrations()) {
            lines.add(line(r.getId(), r.getStudent().getId(), r.getCourse().getCode(), r.getSemester()));
        }
        write("registrations.csv", lines);
    }

    public void loadRegistrations(RegistrationManager rm, StudentManager sm, CourseManager cm) {
        for (String[] a : read("registrations.csv")) {
            rm.addLoaded(new Registration(a[0], sm.findById(a[1]), cm.findByCode(a[2]), a[3]));
        }
    }

    // ---------- grades ----------
    public void saveGrades(GradeManager gm) {
        List<String> lines = new ArrayList<>();
        for (Grade g : gm.listGrades()) {
            lines.add(line(g.getId(), g.getStudent().getId(), g.getCourse().getCode(), g.getMark()));
        }
        write("grades.csv", lines);
    }

    public void loadGrades(GradeManager gm, StudentManager sm, CourseManager cm) {
        for (String[] a : read("grades.csv")) {
            gm.addGrade(new Grade(a[0], sm.findById(a[1]), cm.findByCode(a[2]), Double.parseDouble(a[3])));
        }
    }

    // ---------- attendance ----------
    public void saveAttendance(AttendanceManager am) {
        List<String> lines = new ArrayList<>();
        for (Attendance a : am.listAttendance()) {
            lines.add(line(a.getId(), a.getStudent().getId(), a.getCourse().getCode(), a.getDate(), a.isPresent()));
        }
        write("attendance.csv", lines);
    }

    public void loadAttendance(AttendanceManager am, StudentManager sm, CourseManager cm) {
        for (String[] a : read("attendance.csv")) {
            am.addLoaded(new Attendance(a[0], sm.findById(a[1]), cm.findByCode(a[2]),
                    LocalDate.parse(a[3]), Boolean.parseBoolean(a[4])));
        }
    }
}
