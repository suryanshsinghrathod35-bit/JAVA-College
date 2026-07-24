import java.util.Scanner;
public class Assign_1extra {
    public static void main(String a[]){
        int num1;
        int num2;
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter value 1: ");
        num1=inp.nextInt();
        System.out.print("Enter value 2: ");
        num2=inp.nextInt();
        inp.close();
        System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
        System.out.println(num1 + "-" + num2 + "=" +  (num1 - num2));
        System.out.println(num1 + "x" + num2 + "=" + (num1 * num2));
        if(num1>num2){
            System.out.println(num1 + "/" + num2 + "=" + (num1 / num2));
        }
        else if(num2>num1){
            System.out.println(num2 + "/" + num1 + "=" + (num2 / num1));
        }
        
    }
}
