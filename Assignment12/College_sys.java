import Exercise1.Student_details;
import Exercise1.Faculty_details;
public class College_sys {
    public static void main(String[] args){
        Student_details s1 = new Student_details();
        Faculty_details f1 = new Faculty_details();
        s1.personal_details("Mahesh", "Pandey");
        s1.educational_details("Mechanical", 17685);
        f1.faculty_personal_details("Harish", "Chandra");
        f1.professional_details("CSE", 4536);
    }
}
