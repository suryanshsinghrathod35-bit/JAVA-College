import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class ButtonEventDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Button Click Event");

        JButton button = new JButton("Click Me");
        button.setBounds(750,450,120,30);

        JLabel label = new JLabel();
        label.setBounds(750,475,250,30);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Hii Buddy!! How are you??");
            }
        });

        frame.add(button);
        frame.add(label);

        frame.setSize(350, 220);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}