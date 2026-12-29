package spartan.example.Design.Patterns.Strategy;

interface DiscountStrategy { int apply(int price, int quantity); }

class PercentageOff implements DiscountStrategy {
    public int apply(int price, int quantity) { return price * quantity * 90 / 100; }
}

class FlatOff implements DiscountStrategy {
    public int apply(int price, int quantity) { return Math.max(0, price * quantity - 200); }
}

class BuyOneGetOne implements DiscountStrategy {
    public int apply(int price, int quantity) { return price * ((quantity + 1) / 2); }
}

class BankOffer implements DiscountStrategy {
    public int apply(int price, int quantity) {
        int total = price * quantity;
        return total >= 1500 ? total - 150 : total;
    }
}

public class DiscountDemo {
    static void show(String name, DiscountStrategy strategy) {
        System.out.println(name + ": " + strategy.apply(500, 4));
    }

    public static void main(String[] args) {
        show("10% off", new PercentageOff());
        show("Flat 200 off", new FlatOff());
        show("Buy one get one", new BuyOneGetOne());
        show("Bank offer", new BankOffer());
    }
}
