import java.io.*;

public class PatientFileDemo {
    public static void main(String[] args) {
        try {
            // Writing to file
            FileWriter writer = new FileWriter("patient.txt");
            writer.write("Patient ID: P505\n");
            writer.write("Name: Jane Smith\n");
            writer.write("Age: 45\n");
            writer.write("Diagnosis: Viral Fever\n");
            writer.close();
            System.out.println("Data Written successfully.\n");

            // Reading from file
            FileReader reader = new FileReader("patient.txt");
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