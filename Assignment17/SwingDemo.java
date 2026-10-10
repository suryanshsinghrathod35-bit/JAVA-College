import javax.swing.*;

public class SwingDemo { 
    public static void main(String[] args){ 
        JFrame frame = new JFrame("Swing Demo"); 
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Welcome to know about me page!"); 
        JLabel label2 = new JLabel("Name: Suryansh Singh Rathod"); 
        JLabel label3 = new JLabel("SY CSE at SIT Pune"); 
        JLabel label4 = new JLabel("I am from Jaipur, Rajasthan"); 
        JLabel label5 = new JLabel("I got 93 percentile in JEE Mains"); 

        frame.add(label); 
        frame.add(label2); 
        frame.add(label3); 
        frame.add(label4); 
        frame.add(label5); 

        frame.setSize(350, 200); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
}
