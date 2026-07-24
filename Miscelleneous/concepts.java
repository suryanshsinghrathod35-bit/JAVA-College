class Geeks {

    // data members of the class
    String name;
    int id;

    // Parameterized Constructor
    Geeks(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Copy Constructor
    Geeks(Geeks obj2) {
        this.name = obj2.name;
        this.id = obj2.id;
    }
}

class Student {
    String name;

    // Constructor
    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Suryansh");
        s1.display();
        int k = 3;
        int h = 2;
        System.out.println(k);
        System.out.println(h);
        int nums[][] = new int[2][2];
        nums[0][0] = 3;
        nums[0][1] = 4;
        nums[1][0] = 5;
        nums[1][1] = 6;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(nums[i][j]);
                switch (nums[i][j]) {
                    case 3:
                        System.out.println("This is three");
                        continue;
                    case 4:
                        System.out.println("This is four");
                        continue;
                    case 5:
                        System.out.println("This is five");
                        continue;
                    case 6:
                        System.out.println("This is six");
                        continue;
                }
            }
        }
        // This would invoke the parameterized constructor
        System.out.println("First Object");
        Geeks geek1 = new Geeks("Sweta", 68);
        System.out.println("GeekName: " + geek1.name
                + " and GeekId: " + geek1.id);

        System.out.println();

        // This would invoke the copy constructor
        Geeks geek2 = new Geeks(geek1);
        System.out.println(
                "Copy Constructor used Second Object");
        System.out.println("GeekName: " + geek2.name
                + " and GeekId: " + geek2.id);

    }
}