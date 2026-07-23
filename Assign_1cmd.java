public class Assign_1cmd {
    public static void main(String a[]) {
        
        int num1 = Integer.parseInt(a[0]);
        int num2 = Integer.parseInt(a[1]);

        System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
        System.out.println(num1 + "-" + num2 + "=" +  (num1 - num2));
        System.out.println(num1 + "x" + num2 + "=" + (num1 * num2));
        
        if (num1 > num2) {
            System.out.println(num1 + "/" + num2 + "=" + (num1 / num2));
        } else if (num2 > num1) {
            System.out.println(num2 + "/" + num1 + "=" + (num2 / num1));
        }
    }
}

