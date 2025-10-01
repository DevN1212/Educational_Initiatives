package Structural;

// Target Interface
interface FoodOrder {
    void placeOrder(String item, int qty);
}

// Adaptee (incompatible API)
class ThirdPartyRestaurantAPI {
    public void sendOrder(String dish, int count) {
        System.out.println("Order placed to restaurant: " + count + "x " + dish);
    }
}

// Adapter
class FoodOrderAdapter implements FoodOrder {
    private ThirdPartyRestaurantAPI api = new ThirdPartyRestaurantAPI();
    public void placeOrder(String item, int qty) {
        api.sendOrder(item, qty);
    }
}

// Demo
public class AdapterFood {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrderAdapter();
        order.placeOrder("Pizza", 2);
        order.placeOrder("Burger", 3);
    }
}

