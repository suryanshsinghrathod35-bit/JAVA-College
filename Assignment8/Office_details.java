class Employee{
    Employee(){
        System.out.println("Employee ID: " + 198);
    }
    void organisation(){
        System.out.println("Works in Eternal Limited");
    }
}
class Manager extends Employee{
    Manager(){
        super();
        System.out.println("Employee Name: " + "Mahesh");
        System.out.println("Employee Department: " + "Marketing");
    }
    void display_details(){
        super.organisation();
    }
}
public class Office_details {
    public static void main(String[] args){
        Manager m = new Manager();
        m.display_details();
    }
}
