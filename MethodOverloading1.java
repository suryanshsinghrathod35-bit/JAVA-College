class Calculator {
    static int count=0;
    Calculator(){
        count++;
    }
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
    static void displayCount(){
        System.out.println("Objects created: " + count);
    }
}
public class MethodOverloading1{
    public static void main(String[] args){
        Calculator c1 = new Calculator();
        Calculator c2 = new Calculator();
        System.out.println("Addition of two integers: " + c1.add(10, 20));
        System.out.println("Addition of Two doubles: " + c2.add(12.5, 8.5));
        System.out.println("Addition of three integers: " + c1.add(5, 10, 15));
        Calculator.displayCount();
    }
}
