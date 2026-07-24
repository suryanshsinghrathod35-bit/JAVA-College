import java.util.ArrayList;
import java.util.Scanner;
public class StudentAdmission {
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
        sc.close();
}
}
