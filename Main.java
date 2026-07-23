public class Main
{
	//Method 
	static int square(int number)
	{
		return number * number;
	}
public static void main(String[] args)
	{
		//Variables 
		String name = "Suryansh";
		int age = 19;
		double salary = 20000.50;
		int result = square(6);
		System.out.println("Name	: " + name);
		System.out.println("Age	: " + age);
		System.out.println("Salary	: " + salary);
		System.out.println("Arithmetic operations: ");
		System.out.println("Square of 6 =	: " + result);
		int num1 = 6;
        int num2 = 12;
        System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
        System.out.println(num1 + "-" + num2 + "=" +  (num1 - num2));
        System.out.println(num1 + "x" + num2 + "=" + (num1 * num2));
        System.out.println(num2 + "/" + num1 + "=" + (num2 / num1));
	}
}