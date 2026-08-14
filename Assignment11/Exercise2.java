interface Switchable{
    void turnON();
}
class Light implements Switchable{
    public void turnON(){
        System.out.println("Light is now ON");
    }
}
class Fan implements Switchable{
    public void turnON(){
        System.out.println("Fan is now ON");
    }
}
public class Exercise2 {
    public static void main(String[] args){
        Light l1 = new Light();
        l1.turnON();
        Fan f1 = new Fan();
        f1.turnON();
    }
}
