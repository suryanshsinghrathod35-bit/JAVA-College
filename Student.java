class Student {
    String name;
    int id;
    //Default constructor
    Student(){
        name="Suryansh";
        id=198;
    }

    //Parameterized constructor
    Student(int i, String n){
        id=i;
        name=n;
    }

    //Copy constructor
    Student(Student s){
        id=s.id;
        name=s.name;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }

    public static void main(String[] args){
    Student s1= new Student();
    Student s2= new Student(173, "Satwik");
    Student s3 = new Student(s2);
    System.out.println("Using Default Constructor");
    s1.display();
    System.out.println("Using Parameterized Constructor");
    s2.display();
    System.out.println("Using Copy Constructor");
    s3.display();
}

}
