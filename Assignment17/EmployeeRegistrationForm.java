import javax.swing.*;

public class EmployeeRegistrationForm {
    public static void main(String[] args){
        JFrame frame = new JFrame("Employee Registration Form");
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Employee Registration Form");
        JLabel label1 = new JLabel("Employee ID:");
        JTextField idField = new JTextField(20);
        JLabel label2 = new JLabel("Name:");
        JTextField nameField = new JTextField(20);
        JLabel label3 = new JLabel("Department:");
        JTextField deptField = new JTextField(20);
        JLabel label4 = new JLabel("Salary:");
        JTextField salaryField = new JTextField(20);
        JButton submit = new JButton("Submit");

        submit.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                "Employee Details\n\n"
                + "Employee ID: " + idField.getText() + "\n"
                + "Name: " + nameField.getText() + "\n"
                + "Department: " + deptField.getText() + "\n"
                + "Salary: " + salaryField.getText(),
                "Employee Information",
                JOptionPane.INFORMATION_MESSAGE);
        });

        frame.add(title);
        frame.add(label1);
        frame.add(idField);
        frame.add(label2);
        frame.add(nameField);
        frame.add(label3);
        frame.add(deptField);
        frame.add(label4);
        frame.add(salaryField);
        frame.add(submit);

        frame.setSize(350, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}