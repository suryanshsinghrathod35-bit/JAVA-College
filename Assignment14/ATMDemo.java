import java.util.Scanner;
public class ATMDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance;
        int withdrawalAmount;
        try {
            System.out.println("Enter Balance amount: ");
            balance=sc.nextInt();
            System.out.println("Enter withdrawal amount: ");
            withdrawalAmount=sc.nextInt();
            sc.close();
            if (withdrawalAmount <= 0 || withdrawalAmount > balance) {
                throw new IllegalArgumentException("Invalid Amount: Must be greater than zero and within balance limits.");
            }
            
            balance = balance - withdrawalAmount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Catch block: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("General Exception");
        }
        
        System.out.println("ATM Program Continues...");
    }
}