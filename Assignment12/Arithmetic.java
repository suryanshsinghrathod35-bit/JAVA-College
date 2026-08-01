import Mypackage.Calculator;
public class Arithmetic{
    public static void main(String[] args)
    {
        Calculator c = new Calculator();
        int n1=5;
        int n2=4;
        int sum=c.add(n1, n2);
        int difference=c.subtract(n1, n2);
        int product=c.multiply(n1, n2);
        int modulus=c.modulus(n1, n2);
        System.out.println("Sum of numbers: " + sum);
        System.out.println("Difference of numbers: " + difference);
        System.out.println("Product of numbers: " + product);
        System.out.println("Modulus of numbers: " + modulus);
    }
}
