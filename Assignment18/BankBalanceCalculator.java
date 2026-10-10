import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class BankBalanceCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Bank Balance Calculator");

        JLabel label1 = new JLabel("Initial Balance:");
        label1.setBounds(20,20,120,25);
        JTextField balanceField = new JTextField();
        balanceField.setBounds(160,20,180,25);

        JLabel label2 = new JLabel("Transaction Amount:");
        label2.setBounds(20,60,130,25);
        JTextField amountField = new JTextField();
        amountField.setBounds(160,60,180,25);

        JButton depositButton = new JButton("Deposit");
        depositButton.setBounds(20,110,150,30);
        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(190,110,150,30);

        JLabel result = new JLabel();
        result.setBounds(20,160,320,30);

        double[] balance = new double[1];
        boolean[] started = new boolean[1];

        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (!started[0]) {
                        balance[0] = Double.parseDouble(balanceField.getText());
                        started[0] = true;
                        balanceField.setEditable(false);
                    }
                    double amount = Double.parseDouble(amountField.getText());
                    balance[0] = balance[0] + amount;
                    result.setText("Updated Balance: " + balance[0]);
                } catch (NumberFormatException ex) {
                    result.setText("Please enter valid numbers!");
                }
            }
        });

        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (!started[0]) {
                        balance[0] = Double.parseDouble(balanceField.getText());
                        started[0] = true;
                        balanceField.setEditable(false);
                    }
                    double amount = Double.parseDouble(amountField.getText());
                    if (amount > balance[0]) {
                        result.setText("Insufficient balance!");
                    } else {
                        balance[0] = balance[0] - amount;
                        result.setText("Updated Balance: " + balance[0]);
                    }
                } catch (NumberFormatException ex) {
                    result.setText("Please enter valid numbers!");
                }
            }
        });

        frame.add(label1);
        frame.add(balanceField);
        frame.add(label2);
        frame.add(amountField);
        frame.add(depositButton);
        frame.add(withdrawButton);
        frame.add(result);

        frame.setSize(380, 260);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}