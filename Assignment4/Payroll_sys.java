import java.util.Scanner;
public class Payroll_sys {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Integer IDobj = null;
        Double SalaryOBJ = null;
        Double BonusOBJ = null;
        while(true){
            int empID;
            System.out.println("Enter Employee ID: ");
            if(sc.hasNextInt()){
                empID = sc.nextInt();
                IDobj = empID;
                break;
                }
            else{
                System.out.println("Enter correct ID format");
                sc.next();
            }
        }
        while(true){
            double salary;
            System.out.println("Enter base Salary: ");
            if(sc.hasNextDouble()){
                salary = sc.nextDouble();
                SalaryOBJ = salary;
                break;
            }
            else{
                System.out.println("Enter only numeric values");
                sc.next();
            }
        }
        while(true){
            double bonus;
            System.out.println("Enter expected bonus added: ");
            if(sc.hasNextDouble()){
                bonus = sc.nextDouble();
                BonusOBJ = bonus;
                break;
            }
            else{
                System.out.println("Enter only numeric values");
                sc.next(); 
            }    
        }
        sc.close();
        Double netSalary = (SalaryOBJ*12) + BonusOBJ;
        System.out.println("Employee Id: " + IDobj);
        System.out.println("Total yearly salary calculated: " + netSalary);
    }
}
