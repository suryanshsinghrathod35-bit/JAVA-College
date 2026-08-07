interface category{
    void type();
    void product_price(int p);
    void discount_offers(int d);
};
class Electronic implements category{
    public void type(){
        System.out.println("Type: Electronics item");
    }
    public void product_price(int p){
        System.out.println("Price of product: " + p);
    }
    public void discount_offers(int d){
        System.out.println("Discounts applicable: " + d);
    }
}
class Clothing implements category{
    public void type(){
        System.out.println("Type: Clothing item");
    }
    public void product_price(int p){
        System.out.println("Total amount of Outfits: " + p);
    }
    public void discount_offers(int d){
        System.out.println("Discounts applicable: " + d);
    }
}
class Grocery implements category{
    public void type(){
        System.out.println("Type: Grocery item");
    }
    public void product_price(int p){
        System.out.println("Total amount for grocery: " + p);
    }
    public void discount_offers(int d){
        System.out.println("Discounts applicable: " + d);
    }
}
public class E_commerce_sys {
    public static void main(String[] args){
        Electronic e = new Electronic();
        e.type();
        e.product_price(35000);
        e.discount_offers(500);
        Clothing c = new Clothing();
        c.type();
        c.product_price(2000);
        c.discount_offers(100);
        Grocery g = new Grocery();
        g.type();
        g.product_price(500);
        g.discount_offers(60);
    }
}
