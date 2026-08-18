import java.io.*;

public class EmployeeFileDemo {
    public static void main(String[] args) {
        try {
            // Writing to file
            FileWriter writer = new FileWriter("employee.txt");
            writer.write("Employee ID: E101\n");
            writer.write("Name: John Doe\n");
            writer.write("Department: Software Engineering\n");
            writer.close();
            System.out.println("Data Written successfully.\n");

            // Reading from file
            FileReader reader = new FileReader("employee.txt");
            BufferedReader br = new BufferedReader(reader);
            String line;
            System.out.println("Contents of file:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            reader.close();
        } catch (IOException e) {
            System.out.println("File Error:" + e.getMessage());
        }
    }
}