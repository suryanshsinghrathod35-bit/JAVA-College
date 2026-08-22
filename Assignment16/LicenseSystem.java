import java.io.IOException;
import java.util.Scanner;

public class LicenseSystem {
    static void checkAge(double age) throws IOException{
        if(age<18){
            throw new IOException("Age must be 18 or above to be eligible");
        }
        System.out.println("Congratulations, your are eligible to apply for a Driving License.");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double age;
        try{
            System.out.println("Enter age to check eligibility");
            age = sc.nextInt();
            checkAge(age);
            sc.close();
        }
        catch(IOException e){
            System.out.println("Exception: " + e.getMessage());
        }
    }
}

