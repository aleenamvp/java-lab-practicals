import javax.swing.*;

public class Practical12 {
    public static void main(String[] args) {

        JFrame f = new JFrame("Student Form");
        f.setSize(400, 400);
        f.setLayout(new java.awt.FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Menu
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");

        exit.addActionListener(e -> System.exit(0));

        file.add(exit);
        bar.add(file);
        f.setJMenuBar(bar);

        // Components
        JTextField name = new JTextField(15);

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        JComboBox<String> course = new JComboBox<>(
            new String[]{"B.Tech", "MCA", "M.Tech"}
        );

        JCheckBox agree = new JCheckBox("I agree");
        JButton submit = new JButton("Submit");
        JTextArea out = new JTextArea(8, 30);

        f.add(new JLabel("Name:"));
        f.add(name);
        f.add(male);
        f.add(female);
        f.add(course);
        f.add(agree);
        f.add(submit);
        f.add(new JScrollPane(out));

        submit.addActionListener(e -> {
            String g = male.isSelected() ? "Male" :
                       female.isSelected() ? "Female" : "-";

            out.setText("Name: " + name.getText()
                + "\nGender: " + g
                + "\nCourse: " + course.getSelectedItem()
                + "\nAgreed: " + agree.isSelected());
        });

        f.setVisible(true);
    }
}