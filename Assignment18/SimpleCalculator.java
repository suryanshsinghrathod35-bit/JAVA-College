import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class SimpleCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Calculator");

        JLabel label1 = new JLabel("First Number:");
        label1.setBounds(20,20,100,25);
        JTextField field1 = new JTextField();
        field1.setBounds(130,20,150,25);

        JLabel label2 = new JLabel("Second Number:");
        label2.setBounds(20,60,100,25);
        JTextField field2 = new JTextField();
        field2.setBounds(130,60,150,25);

        JButton addButton = new JButton("Add");
        addButton.setBounds(20,100,120,30);
        JButton subButton = new JButton("Subtract");
        subButton.setBounds(160,100,120,30);

        JLabel result = new JLabel();
        result.setBounds(20,150,300,30);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(field1.getText());
                    double b = Double.parseDouble(field2.getText());
                    result.setText("Result: " + (a + b));
                } catch (NumberFormatException ex) {
                    result.setText("Please enter valid numbers!");
                }
            }
        });

        subButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(field1.getText());
                    double b = Double.parseDouble(field2.getText());
                    result.setText("Result: " + (a - b));
                } catch (NumberFormatException ex) {
                    result.setText("Please enter valid numbers!");
                }
            }
        });

        frame.add(label1);
        frame.add(field1);
        frame.add(label2);
        frame.add(field2);
        frame.add(addButton);
        frame.add(subButton);
        frame.add(result);

        frame.setSize(320, 230);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}