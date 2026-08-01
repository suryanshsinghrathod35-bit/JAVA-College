final class College{  //class cannot be inherited
    void displayCollege(){
        System.out.println("College Name: SIT Pune");
    }
}
class Animal{
    final void sound(){  //can't be modified by child class
        System.out.println("Animals make different sound");
    }
}
class Dog extends Animal{
    void displayDog(){
        System.out.println("Dog barks");
    }
}
public class final_keyword {
    public static void main(String[] args){
        final int max_marks=100;  //cannot be changed
        System.out.println("Max marks: "+ max_marks);
        Animal a = new Animal();
        a.sound();
        Dog d = new Dog();
        d.displayDog();
        College c = new College();
        c.displayCollege();    
    }
}
