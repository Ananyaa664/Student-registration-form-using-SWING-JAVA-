import javax.swing.*;

public class StudentForm {
    public static void main(String[] args) {

        JFrame f = new JFrame("Student Form");
        f.setSize(300, 250);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(30, 30, 80, 25);
        JTextField t1 = new JTextField();
        t1.setBounds(100, 30, 150, 25);

        JLabel l2 = new JLabel("Roll No:");
        l2.setBounds(30, 70, 80, 25);
        JTextField t2 = new JTextField();
        t2.setBounds(100, 70, 150, 25);

        JButton b = new JButton("Submit");
        b.setBounds(90, 120, 100, 30);

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(b);

        f.setVisible(true);
    }
}