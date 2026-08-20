import java.util.Scanner;

public class OnlineShoppingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantity;
        String productName;
        try {
            System.out.println("Enter Product: ");
            productName=sc.nextLine();
            System.out.println("Enter quantity required: ");
            quantity=sc.nextInt();
            sc.close();

            if (quantity <= 0) {
                throw new IllegalArgumentException("Invalid Quantity: Product quantity must be greater than zero.");
            }
            
            System.out.println("Successfully added " + quantity + " " + productName + " to your cart.");
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Catch block: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("General Exception");
        }
        
        System.out.println("Shopping Program Continues...");
    }
}