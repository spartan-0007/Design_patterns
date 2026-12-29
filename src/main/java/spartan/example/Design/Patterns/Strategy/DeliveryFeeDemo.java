package spartan.example.Design.Patterns.Strategy;

interface DeliveryFeeStrategy { int fee(int cartValue); }

class StandardFee implements DeliveryFeeStrategy {
    public int fee(int cartValue) { return cartValue >= 199 ? 0 : 25; }
}

class RainFee implements DeliveryFeeStrategy {
    public int fee(int cartValue) { return 40; }
}

class SurgeFee implements DeliveryFeeStrategy {
    public int fee(int cartValue) { return cartValue >= 499 ? 20 : 60; }
}

class Cart {
    private final int value;
    Cart(int value) { this.value = value; }
    int total(DeliveryFeeStrategy strategy) { return value + strategy.fee(value); }
}

public class DeliveryFeeDemo {
    public static void main(String[] args) {
        Cart cart = new Cart(150);
        System.out.println("Standard: " + cart.total(new StandardFee()));
        System.out.println("Rain: " + cart.total(new RainFee()));
        System.out.println("Surge: " + cart.total(new SurgeFee()));
    }
}
