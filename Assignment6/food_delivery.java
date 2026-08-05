class Delivery_system{
    String restaurant_name="Hum aur Humara Khaana";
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
}
interface Update{
    void updates();
}
public class food_delivery {
    public static void main(String[] args){
        Delivery_system del = new Delivery_system();
        Delivery_system.Billing_system order1 = del.new Billing_system();
        Delivery_system.Billing_system order2 = del.new Billing_system();
        Delivery_system.Billing_system order3 = del.new Billing_system();
        Delivery_system.Billing_system.display_orders();
        System.out.println("Total bill amount for dine-in: " + order1.total(4, 6, 150));
        System.out.println("Total bill amount for takeaway: " + order2.total(5, 99));
        System.out.println("Total bill amount for Delivery order: " + order3.total(20.25, 4, 250));
        Update deliveries = new Update(){
            public void updates(){
                System.out.println("Order 1 is ready to be served");
                System.out.println("Order 2 is ready to be picked up");
                System.out.println("Order 3 is reaching the destination");
            }
        };
        deliveries.updates();
    }
}
