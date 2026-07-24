class Billing_system{
    static int orders = 0;
    Billing_system(){
        orders++;
    }
    int total(int no_of_people , int no_of_orders, int value_per_order){
        return (no_of_people*10)+(no_of_orders*value_per_order);
    }
    int total(int no_of_orders, int value_per_order){
        return no_of_orders*value_per_order;
    }
    double total(double discount_percent, int no_of_orders, int value_per_order){
        return (no_of_orders*value_per_order)-(no_of_orders*value_per_order)*(discount_percent/100);
    }
    static void display_orders(){
        System.out.println("Number of orders: " + orders);
    }
}
public class Restaurant_system {
    public static void main(String[] args){
        Billing_system order1 = new Billing_system();
        Billing_system order2 = new Billing_system();
        Billing_system order3 = new Billing_system();
        Billing_system.display_orders();
        System.out.println("Total bill amount for dine-in: " + order1.total(4, 6, 150));
        System.out.println("Total bill amount for takeaway: " + order2.total(5, 99));
        System.out.println("Total bill amount for Delivery order: " + order3.total(20.25, 4, 250));
    }
}
