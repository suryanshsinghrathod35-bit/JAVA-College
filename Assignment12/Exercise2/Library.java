package Exercise2;

public class Library {
    public void Book_details(int book_id, String title, int price){
        System.out.println("Book Id: " + book_id);
        System.out.println("Title of Book: " + title);
        System.out.println("price of Book: " + price);
    }
    public void Author_details(String name, int author_ID, float exp){
        System.out.println("Name of author: " + name);
        System.out.println("Author ID: " + author_ID);
        System.out.println("Experience of " + exp + " years");
    }
}
