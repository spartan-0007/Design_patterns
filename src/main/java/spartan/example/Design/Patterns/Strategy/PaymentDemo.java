package spartan.example.Design.Patterns.Strategy;

interface PaymentStrategy { void pay(int amount); }

class UpiPayment implements PaymentStrategy {
    public void pay(int amount) { System.out.println("Paid " + amount + " by UPI"); }
}

class CardPayment implements PaymentStrategy {
    public void pay(int amount) { System.out.println("Paid " + amount + " by card"); }
}

class CashOnDelivery implements PaymentStrategy {
    public void pay(int amount) { System.out.println(amount + " due on delivery"); }
}

public class PaymentDemo {
    static void checkout(PaymentStrategy strategy) { strategy.pay(1500); }

    public static void main(String[] args) {
        checkout(new UpiPayment());
        checkout(new CardPayment());
        checkout(new CashOnDelivery());
    }
}
