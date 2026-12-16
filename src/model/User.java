package model;

import java.util.List;

/** Base class of every user (Admin, Instructor, Student). Each subclass decides its own permissions. */
public abstract class User {

    // permission names, used for access control
    public static final String MANAGE_STUDENTS = "MANAGE_STUDENTS";
    public static final String MANAGE_DEPARTMENTS = "MANAGE_DEPARTMENTS";
    public static final String MANAGE_COURSES = "MANAGE_COURSES";
    public static final String REGISTER_COURSES = "REGISTER_COURSES";
    public static final String ENTER_GRADES = "ENTER_GRADES";
    public static final String RECORD_ATTENDANCE = "RECORD_ATTENDANCE";
    public static final String VIEW_HISTORY = "VIEW_HISTORY";           // history of any student
    public static final String VIEW_OWN_HISTORY = "VIEW_OWN_HISTORY";   // only his own history
    public static final String VIEW_REPORTS = "VIEW_REPORTS";

    private final String id;
    private final Role role;
    private String name, email, phone, username, password;

    public User(String id, String name, String email, String phone, String username, String password, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    /** Updates the personal info. The ID can never be changed. */
    public boolean updateProfile(String name, String email, String phone) {
        if (name.isEmpty()) {
            return false;
        }
        this.name = name;
        this.email = email;
        this.phone = phone;
        return true;
    }

    public boolean hasPermission(String permission) {
        return getPermissions().contains(permission);
    }

    public abstract List<String> getPermissions();

    /** Copies the editable data of another user (the ID stays the same). */
    public void copyFrom(User other) {
        name = other.name;
        email = other.email;
        phone = other.phone;
        username = other.username;
        password = other.password;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
