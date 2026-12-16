package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/** Small helpers that keep the panels short. */
public class Ui {

    // ---------- messages ----------
    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message);
    }

    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirm(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    // ---------- components ----------
    public static JButton button(String text, ActionListener action) {
        JButton b = new JButton(text);
        b.addActionListener(action);
        return b;
    }

    public static String text(JTextField field) {
        return field.getText().trim();
    }

    /** Replaces the items of a combo box and keeps the old selection if it still exists. */
    public static <T> void fill(JComboBox<T> box, List<T> items) {
        Object old = box.getSelectedItem();
        box.removeAllItems();
        for (T item : items) {
            box.addItem(item);
        }
        if (old != null) {
            box.setSelectedItem(old);
        }
    }

    // ---------- tables ----------
    /** A table model whose cells cannot be edited. */
    public static DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static JTable table(String... columns) {
        JTable t = new JTable(model(columns));
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return t;
    }

    public static void clear(JTable t) {
        ((DefaultTableModel) t.getModel()).setRowCount(0);
    }

    public static void addRow(JTable t, Object... row) {
        ((DefaultTableModel) t.getModel()).addRow(row);
    }

    /** The text of a column in the selected row, or null if no row is selected. */
    public static String selected(JTable t, int column) {
        int row = t.getSelectedRow();
        return row < 0 ? null : String.valueOf(t.getValueAt(row, column));
    }

    // ---------- layout: Strings become labels, everything else is added as it is ----------
    private static JPanel panel(LayoutManager layout, Object[] items) {
        JPanel p = new JPanel(layout);
        for (Object o : items) {
            p.add(o instanceof String ? new JLabel((String) o) : (Component) o);
        }
        return p;
    }

    /** Label + field pairs, one pair per line. */
    public static JPanel form(Object... items) {
        return panel(new GridLayout(0, 2, 5, 5), items);
    }

    /** Everything in one line. */
    public static JPanel row(Object... items) {
        return panel(new FlowLayout(FlowLayout.LEFT), items);
    }
}
