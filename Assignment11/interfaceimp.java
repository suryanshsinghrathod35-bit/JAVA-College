interface Vehicle{
    void start();
    void stop();
}
class Car implements Vehicle{
    public void start(){
        System.out.println("Car is starting");
    }
    public void stop(){
        System.out.println("Car stopped");
    }
}
class Bike implements Vehicle{
    public void start(){
        System.out.println("Bike is starting");
    }
    public void stop(){
        System.out.println("Bike stopped");
    }
}
public class interfaceimp{
    public static void main(String[] args){
        Car c1 = new Car();
        c1.start();
        c1.stop();
        Bike b1 = new Bike();
        b1.start();;
        b1.stop();
    }
}