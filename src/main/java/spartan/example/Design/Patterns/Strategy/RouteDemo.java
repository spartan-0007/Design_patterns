package spartan.example.Design.Patterns.Strategy;

interface RouteStrategy { int minutes(int km); }

class CarRoute implements RouteStrategy {
    public int minutes(int km) { return km * 60 / 30; }
}

class BikeRoute implements RouteStrategy {
    public int minutes(int km) { return km * 60 / 25; }
}

class WalkingRoute implements RouteStrategy {
    public int minutes(int km) { return km * 60 / 5; }
}

class TransitRoute implements RouteStrategy {
    public int minutes(int km) { return 10 + km * 60 / 20; }
}

public class RouteDemo {
    static void show(String mode, RouteStrategy strategy) {
        System.out.println(mode + ": " + strategy.minutes(10) + " min");
    }

    public static void main(String[] args) {
        show("Car", new CarRoute());
        show("Bike", new BikeRoute());
        show("Walking", new WalkingRoute());
        show("Public transport", new TransitRoute());
    }
}
