import java.util.Scanner;
abstract class Food_order{
    abstract double calculateBill(int no_of_orders, double value_per_order);
}
class DineInOrder extends Food_order{
    double calculateBill(int no_of_orders, double value_per_order){
        return (no_of_orders*value_per_order);
    }
}
class TakeAwayOrder extends Food_order{
     double calculateBill(int no_of_orders, double value_per_order){
        return no_of_orders*value_per_order;
}
}
public class Dining_sys{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose order method");
        System.out.println("1. Dine in");
        System.out.println("2. Take away");
        System.out.println("Enter choice: ");
        int choice=sc.nextInt();
        double total;
        switch(choice){
            case 1:
                DineInOrder d1 = new DineInOrder();
                total= d1.calculateBill(4, 399.49);
                System.out.println("Total bill amount: " + total);
                break;
            case 2:
                TakeAwayOrder t1 = new TakeAwayOrder();
                total = t1.calculateBill(3, 249.99);
                System.out.println("Total bill amount: " + total);
                break;
            default:
                System.out.println("Invalid Option");
    }sc.close();
}
}