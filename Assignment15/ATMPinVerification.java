import java.util.Scanner;
public class ATMPinVerification {
    static void verifyPIN(int pin) throws Exception {
        int correctPIN = 5696;
        if (pin != correctPIN) {
            throw new Exception("Invalid PIN. Transaction cancelled.");
        }
        System.out.println("PIN verified successfully. Please select your transaction.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pin;
        try {
            System.out.println("Enter your ATM pin");
            pin = sc.nextInt();
            verifyPIN(pin);
            sc.close(); 
        } 
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } 
        finally {
            System.out.println("The verification process has completed.");
        }
    }
}