class Vehicle_details{
    Vehicle_details(){
        System.out.println("Model Name: " + "Duster");
        System.out.println("Brand: " + "Renault");
        System.out.println("Years old the car is: " + 6);
    }
}
class Insurance extends Vehicle_details{
    Insurance(){
        super();
        System.out.println("Insurance Company: " + "SunRise Insurance");
    }
    void display_details(){
        System.out.println("Amount to be paid: " + 98760.59);
    }
}
public class VehicleInsurance_sys {
    public static void main(String[] args){
        Insurance ins = new Insurance();
        ins.display_details();
    }
}
