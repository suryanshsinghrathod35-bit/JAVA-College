abstract class Shape{
    abstract void draw();
    void display(){
        System.out.println("This is a Shape");
    }
}
class Circle extends Shape{
    void draw(){
        System.out.println("Drawing a circle");
    }
}
class Rectangle extends Shape{
    void draw(){
        System.out.println("Drawing a Rectangle");
    }
}
public class abstractex{
    public static void main(String[] args){
        Circle c = new Circle();
        c.draw();
        Rectangle r = new Rectangle();
        r.draw();
    }
}