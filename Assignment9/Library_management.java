class Library_sys{
    final int isbn=20075;
    String title;
    String author;
    double price;
    Library_sys(String t, String a, double pr){
        title=t;
        author=a;
        price=pr;
    }
    void display(){
        System.out.println("Book's title: " + title);
        System.out.println("ISBN No. :" + isbn);
        System.out.println("Author's name: " + author);
        System.out.println("Price of book: " + price);
    }
}
public class Library_management {
    public static void main(String[] args){
        Library_sys b1 = new Library_sys("Programming with JAVA", "Ravikant Shekhar", 499.99);
        b1.display();
    }
}
