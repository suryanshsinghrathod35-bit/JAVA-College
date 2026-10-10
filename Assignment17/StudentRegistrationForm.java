import javax.swing.*;
public class StudentRegistrationForm {
    public static void main(String[] args){
        JFrame frame = new JFrame("Student Registration Form");
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Student Registration Form");
        JLabel label1 = new JLabel("Name:");
        JTextField nameField = new JTextField(20);
        JLabel label2 = new JLabel("Roll Number:");
        JTextField rollField = new JTextField(20);
        JLabel label3 = new JLabel("Email:");
        JTextField emailField = new JTextField(20);
        JLabel label4 = new JLabel("Branch:");
        JTextField branchField = new JTextField(20);
        JButton submit = new JButton("Register");

        submit.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                "Student Registered Successfully!\n\n"
                + "Name: " + nameField.getText() + "\n"
                + "Roll Number: " + rollField.getText() + "\n"
                + "Email: " + emailField.getText() + "\n"
                + "Branch: " + branchField.getText());
        });

        frame.add(title);
        frame.add(label1);
        frame.add(nameField);
        frame.add(label2);
        frame.add(rollField);
        frame.add(label3);
        frame.add(emailField);
        frame.add(label4);
        frame.add(branchField);
        frame.add(submit);

        frame.setSize(350, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}