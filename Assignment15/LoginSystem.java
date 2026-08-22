import java.util.Scanner;
public class LoginSystem {
    static void verifyPassword(String password) throws Exception {
        String correctPassword = "MySecretPassword123";
        
        if (!password.equals(correctPassword)) {
            throw new Exception("Invalid password entered. Access Denied.");
        }
        System.out.println("Login successful! Welcome to the system.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password;
        try {
            System.out.println("Enter password to get access:");
            password = sc.nextLine();
            verifyPassword(password); 
            sc.close();
        } 
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } 
        finally {
            System.out.println("Login attempt closed.");
        }
    }
}