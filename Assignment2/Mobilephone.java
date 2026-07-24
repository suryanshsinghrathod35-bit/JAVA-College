public class Mobilephone {
    String brand;
    String model;
    double price;
    Mobilephone(){
        brand="Vivo";
        model="Z10 5G";
        price=23599.9;
    }
    Mobilephone(String b,String mo, double p){
        brand=b;
        model=mo;
        price=p;
    }
    Mobilephone(Mobilephone m){
        brand=m.brand;
        model=m.model;
        price=m.price;
    }
    void display(){
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("price: " + price);
    }
    public static void main(String[] args) {
        Mobilephone m1 = new Mobilephone();
        Mobilephone m2 = new Mobilephone("OnePlus","13", 70999.99);
        Mobilephone m3 = new Mobilephone(m2);
        m1.display();
        m2.display();
        m3.display();
    }
}
