interface Printable{
    void role();
    void organisation();
}
class Student implements Printable{
    public void role(){
        System.out.println("Hii, I'm a student");
    }
    public void organisation(){
        System.out.println("Studying at SIT Pune");
    }
}
class Employee implements Printable{
    public void role(){
        System.out.println("Hii, I'm a Senior Engineer");
    }
    public void organisation(){
        System.out.println("Working at Adani Enterprises");
    }
}
public class Exercise1 {
  public static void main(String[] args){
    Student s1 = new Student();
    s1.role();
    s1.organisation();
    Employee e1 = new Employee();
    e1.role();
    e1.organisation();
  }  
}
