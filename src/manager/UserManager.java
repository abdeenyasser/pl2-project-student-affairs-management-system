package manager;

import model.Instructor;
import model.User;

import java.util.ArrayList;
import java.util.List;


public class UserManager {

    private final List<User> users = new ArrayList<>();
    private User currentUser;

    public User login(String username, String password) {
        for (User u : users) {
            if (u.login(username, password)) {
                currentUser = u;
                return u;
            }
        }
        return null;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean addUser(User user) {
        if (findById(user.getId()) != null || findByUsername(user.getUsername()) != null) {
            return false;   
        }
        return users.add(user);
    }

    
    public boolean updateUser(User edited) {
        User stored = findById(edited.getId());
        User sameUsername = findByUsername(edited.getUsername());
        if (stored == null || (sameUsername != null && sameUsername != stored)) {
            return false;
        }
        stored.copyFrom(edited);
        return true;
    }

    public boolean deleteUser(String id) {
        return users.removeIf(u -> u.getId().equals(id));
    }

    public User findById(String id) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public User findByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public List<User> listUsers() {
        return new ArrayList<>(users);
    }

    public List<Instructor> listInstructors() {
        List<Instructor> result = new ArrayList<>();
        for (User u : users) {
            if (u instanceof Instructor) {
                result.add((Instructor) u);
            }
        }
        return result;
    }

    
    public Instructor findInstructorOf(String courseCode) {
        for (Instructor i : listInstructors()) {
            if (i.getCourseCodes().contains(courseCode)) {
                return i;
            }
        }
        return null;
    }

    
    public void assignCourse(String courseCode, Instructor instructor) {
        for (Instructor i : listInstructors()) {
            i.removeCourse(courseCode);
        }
        if (instructor != null) {
            instructor.addCourse(courseCode);
        }
    }
}
