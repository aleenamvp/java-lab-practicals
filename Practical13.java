import java.awt.*;
import java.io.FileWriter;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Custom exception
class InvalidDataException extends Exception {
    InvalidDataException(String msg) {
        super(msg);
    }
}

// Model class
class Student {
    int id;
    String name;
    double score;

    Student(int id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
}

public class Practical13 extends JFrame {

    String url = "jdbc:sqlite:students.db";

    JTextField txtId = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtScore = new JTextField();

    DefaultTableModel model =
        new DefaultTableModel(new String[]{"ID", "Name", "Score"}, 0);

    JLabel status = new JLabel("Ready");

    Practical13() {
        super("Student System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Create table
        try (Connection c = DriverManager.getConnection(url)) {
            c.createStatement().execute(
                "CREATE TABLE IF NOT EXISTS students(id INTEGER PRIMARY KEY, name TEXT, score REAL)"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Layout
        JPanel top = new JPanel(new GridLayout(4, 2));

        top.add(new JLabel("ID:"));
        top.add(txtId);

        top.add(new JLabel("Name:"));
        top.add(txtName);

        top.add(new JLabel("Score:"));
        top.add(txtScore);

        JButton save = new JButton("Save");
        JButton backup = new JButton("Backup to File");

        top.add(save);
        top.add(backup);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        save.addActionListener(e -> saveStudent());
        backup.addActionListener(e -> backupToFile());

        loadTable();
        startThread();

        setVisible(true);
    }

    // Collections
    ArrayList<Student> getAll() {
        ArrayList<Student> list = new ArrayList<>();

        try (Connection c = DriverManager.getConnection(url)) {
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT * FROM students"
            );

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getDouble(3)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    void loadTable() {
        model.setRowCount(0);

        for (Student s : getAll()) {
            model.addRow(new Object[]{s.id, s.name, s.score});
        }
    }

    void saveStudent() {
        try {
            if (txtId.getText().isEmpty()
                || txtName.getText().isEmpty()
                || txtScore.getText().isEmpty()) {

                throw new InvalidDataException("Fill all fields");
            }

            int id = Integer.parseInt(txtId.getText());
            double score = Double.parseDouble(txtScore.getText());

            if (score < 0 || score > 100) {
                throw new InvalidDataException("Score must be 0 to 100");
            }

            try (Connection c = DriverManager.getConnection(url)) {
                PreparedStatement p = c.prepareStatement(
                    "INSERT INTO students VALUES(?,?,?)"
                );

                p.setInt(1, id);
                p.setString(2, txtName.getText());
                p.setDouble(3, score);

                p.executeUpdate();
            }

            loadTable();

            txtId.setText("");
            txtName.setText("");
            txtScore.setText("");

            JOptionPane.showMessageDialog(this, "Saved!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "ID and Score must be numbers"
            );
        } catch (InvalidDataException | SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // File handling
    void backupToFile() {
        try (FileWriter fw = new FileWriter("backup.txt")) {

            for (Student s : getAll()) {
                fw.write(
                    s.id + ", " + s.name + ", " + s.score + "\n"
                );
            }

            JOptionPane.showMessageDialog(
                this, "Saved to backup.txt"
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Backup failed");
        }
    }

    // Multithreading
    void startThread() {
        Thread t = new Thread(() -> {
            while (true) {
                int n = getAll().size();

                SwingUtilities.invokeLater(
                    () -> status.setText("Total records: " + n)
                );

                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        t.setDaemon(true);
        t.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Practical13::new);
    }
}