import java.io.*;
public class FinallyThrowThrows {
    static void checkAge(double age) throws IOException{
        if(age<18){
            throw new IOException("Age must be 18 or above.");
        }
        System.out.println("Eligible for voting.");
    }
    public static void main(String[] args){
        try{
            checkAge(18.5);
        }
        catch(IOException e){
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
