import java.util.Scanner;
abstract class Payment_mode{
    abstract void make_payment();
}
class Credit_card extends Payment_mode{
    void make_payment(){
        System.out.println("You selected Credit card method");
        System.out.println("Enter details and proceed");
    }
}
class Upi_method extends Payment_mode{
    void make_payment(){
        System.out.println("You selected UPI method");
        System.out.println("Enter PIN and proceed");
    }
}
public class Online_paymentsys {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose Payment method");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("Enter choice: ");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                Credit_card c1 = new Credit_card();
                c1.make_payment();
                break;
            case 2:
                Upi_method u1 = new Upi_method();
                u1.make_payment();
                break;
            default:
                System.out.println("Enter valid values");
        }
        sc.close();
    }
}
