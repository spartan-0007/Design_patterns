package spartan.example.Design.Patterns.Strategy;

interface FareStrategy { int fare(int km); }

class NormalFare implements FareStrategy {
    public int fare(int km) { return 50 + 12 * km; }
}

class PeakFare implements FareStrategy {
    public int fare(int km) { return (50 + 12 * km) * 3 / 2; }
}

class AirportFare implements FareStrategy {
    public int fare(int km) { return 50 + 12 * km + 100; }
}

class RentalFare implements FareStrategy {
    public int fare(int km) { return 800 + Math.max(0, km - 40) * 15; }
}

public class RideFareDemo {
    static void show(String name, FareStrategy strategy) {
        System.out.println(name + ": " + strategy.fare(10));
    }

    public static void main(String[] args) {
        show("Normal", new NormalFare());
        show("Peak", new PeakFare());
        show("Airport", new AirportFare());
        show("Rental", new RentalFare());
    }
}
