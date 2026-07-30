class Animal{
    String color = "White";
    Animal(){
        System.out.println("Animal Constructor");
    }
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
        String color = "Black";
        Dog(){
            super();
            System.out.println("Dog Constructor");
        }
        void display(){
            System.out.println("Color of Dog is " + color);
            System.out.println("Color of animal is " + super.color);
            super.sound();
        } 
    }
public class SuperKeyword_demo{
    public static void main(String[] args){
        Dog d = new Dog();
        d.display();
    }
}