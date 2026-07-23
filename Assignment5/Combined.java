import java.util.ArrayList;
import java.util.Scanner;
public class Combined {
    public static void main(String[] args){
        ArrayList<String> tasks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of tasks: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++){
            System.out.println("Enter task" + (i+1) + ": ");
            tasks.add(sc.nextLine());
        }

        StringBuffer sb = new StringBuffer();
        sb.append("To-do List\n");

        for(int i=0;i<tasks.size();i++){
            sb.append((i+1) + "." + tasks.get(i) + "\n");
        }

        System.out.println(sb);
        
        ArrayList<String> courses = new ArrayList<>();
        int choice;

        do{
            System.out.println("\n1.Add Course");
            System.out.println("2.Remove Course");
            System.out.println("3.View Courses");
            System.out.println("4.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter course name: ");
                    String course = sc.nextLine();
                    courses.add(course);
                    System.out.println("Course Added");
                    break;
                
                case 2:
                    System.out.println("Enter course name to remove: ");
                    String remove = sc.nextLine();
                    if(courses.remove(remove)){
                        System.out.println("Course Removed");
                    }
                    else{
                        System.out.println("Course not found");
                    }
                    break;

                case 3:
                    StringBuffer sb2 = new StringBuffer();
                    sb2.append("Registered Courses:\n");
                    for(int i=0;i<courses.size();i++){
                        sb2.append((i+1) + "." + courses.get(i) + "\n");
                    }
                    System.out.println(sb2);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
        while(choice!=4);
            sc.close();
    }
}
