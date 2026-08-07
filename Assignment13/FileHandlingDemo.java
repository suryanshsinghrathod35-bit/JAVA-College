import java.io.*;
public class FileHandlingDemo{
    public static void main(String[] args){
        try{
            //Writing to file
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Welcome to JAVA file handling.\n");
            writer.write("This file is created using FileWriter.");
            writer.close();
            System.out.println("Data Written successfully.\n");

            //Reading from file
            FileReader reader = new FileReader("sample2.txt");
            BufferedReader br = new BufferedReader(reader);
            String line;
            System.out.println("Contents of file");

            while((line = br.readLine()) != null){
                System.out.println(line);
            }
            br.close();
            reader.close();
        } catch(IOException e){
            System.out.println("File Error:" + e.getMessage());
        }
    }
}