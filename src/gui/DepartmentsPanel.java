package gui;

import main.AppData;
import model.Department;
import model.Program;
import model.User;

import javax.swing.*;
import java.awt.*;

/** Admin: manage the departments (top) and the programs of the selected department (bottom). */
public class DepartmentsPanel extends BasePanel {

    private final JTextField depIdField = new JTextField(8), depNameField = new JTextField(15),
            progIdField = new JTextField(8), progNameField = new JTextField(15);
    private final JTable depTable = Ui.table("ID", "Name");
    private final JTable progTable = Ui.table("Program ID", "Program Name");

    public DepartmentsPanel(AppData data, User user) {
        super(data, user);
        setLayout(new GridLayout(2, 1, 10, 10));
        add(section("Departments",
                Ui.row("ID:", depIdField, "Name:", depNameField, Ui.button("Add", e -> addDepartment()),
                        Ui.button("Update", e -> updateDepartment()), Ui.button("Delete", e -> deleteDepartment())),
                depTable));
        add(section("Programs of the selected department",
                Ui.row("ID:", progIdField, "Name:", progNameField, Ui.button("Add", e -> addProgram()),
                        Ui.button("Remove", e -> removeProgram())),
                progTable));

        depTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showPrograms();
            }
        });
    }

    private JPanel section(String title, JPanel top, JTable table) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(title));
        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    @Override
    public void refresh() {
        showDepartments();
    }

    private Department selectedDepartment() {
        return data.departments.findDepartmentById(Ui.selected(depTable, 0));
    }

    private void showDepartments() {
        Ui.clear(depTable);
        for (Department d : data.departments.listDepartments()) {
            Ui.addRow(depTable, d.getId(), d.getName());
        }
    }

    /** Shows the programs of the selected department and copies the department into the form. */
    private void showPrograms() {
        Ui.clear(progTable);
        Department d = selectedDepartment();
        if (d != null) {
            depIdField.setText(d.getId());
            depNameField.setText(d.getName());
            for (Program p : d.getPrograms()) {
                Ui.addRow(progTable, p.getId(), p.getName());
            }
        }
    }

    // ---------- departments ----------
    private void addDepartment() {
        if (Ui.text(depIdField).isEmpty() || Ui.text(depNameField).isEmpty()) {
            Ui.error(this, "Department ID and name are required.");
        } else if (!data.departments.addDepartment(new Department(Ui.text(depIdField), Ui.text(depNameField)))) {
            Ui.error(this, "A department with this ID already exists.");
        } else {
            save();
            showDepartments();
        }
    }

    private void updateDepartment() {
        Department d = selectedDepartment();
        if (d == null || Ui.text(depNameField).isEmpty()) {
            Ui.error(this, "Select a department and enter its new name.");
            return;
        }
        data.departments.updateDepartment(new Department(d.getId(), Ui.text(depNameField)));
        save();
        showDepartments();
    }

    private void deleteDepartment() {
        Department d = selectedDepartment();
        if (d == null) {
            Ui.error(this, "Select a department first.");
        } else if (!data.students.filterByDepartment(d.getId()).isEmpty()
                || !data.courses.listCoursesByDepartment(d.getId()).isEmpty()) {
            Ui.error(this, "This department still has students or courses, so it cannot be deleted.");
        } else if (Ui.confirm(this, "Delete department " + d.getName() + " and its programs?")) {
            data.departments.deleteDepartment(d.getId());
            save();
            showDepartments();
        }
    }

    // ---------- programs ----------
    private void addProgram() {
        Department d = selectedDepartment();
        if (d == null || Ui.text(progIdField).isEmpty() || Ui.text(progNameField).isEmpty()) {
            Ui.error(this, "Select a department and enter the program ID and name.");
        } else if (!data.departments.addProgram(d.getId(), new Program(Ui.text(progIdField), Ui.text(progNameField), d))) {
            Ui.error(this, "A program with this ID already exists.");
        } else {
            save();
            showPrograms();
        }
    }

    private void removeProgram() {
        Department d = selectedDepartment();
        String programId = Ui.selected(progTable, 0);
        if (d == null || programId == null) {
            Ui.error(this, "Select a program from the programs table first.");
        } else if (!data.students.filterByProgram(programId).isEmpty()) {
            Ui.error(this, "Some students are in this program, so it cannot be removed.");
        } else {
            data.departments.removeProgram(d.getId(), programId);
            save();
            showPrograms();
        }
    }
}
