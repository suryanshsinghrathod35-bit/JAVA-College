class Vehicle_program{
    String modelName = "Bolero";
    int cost = 430000;

    class Vehicle_data{
        void display_details(){
            System.out.println("Model of the Vehicle is " + modelName);
            System.out.println("Cost of Vehicle is " + cost);
        }
    }
}
interface MyCar{
    void Car_details();
}
public class Vehicle {
    public static void main(String[] args){
        Vehicle_program veh = new Vehicle_program();
        Vehicle_program.Vehicle_data data = veh.new Vehicle_data();
        data.display_details();
        MyCar car = new MyCar() {
            public void Car_details(){
                System.out.println("I own Renault Duster");
            }
        };
        car.Car_details();
    }
}
