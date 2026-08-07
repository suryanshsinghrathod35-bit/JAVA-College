interface Area{
    void ShapeArea();
};
class Shape implements Area{
    public void ShapeArea(){
        System.out.println("Area of shapes Circle and Rectangle");
    }
}
class Circle extends Shape{
    void CircleArea(int r){
        System.out.println("Circle's Area: " + (3.14*r*r));
    }
}
class Rectangle extends Shape{
    void RectangleArea(int l, int b){
        System.out.println("Rectangle's Area: " + (l*b));
    }
}
public class AreaCalculator {
    public static void main(String[] args){
        Circle c = new Circle();
        Rectangle rect = new Rectangle();
        Shape s = new Shape();
        s.ShapeArea();
        c.CircleArea(5);
        rect.RectangleArea(4, 6);
    }
}
