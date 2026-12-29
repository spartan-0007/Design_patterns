package spartan.example.Design.Patterns.Strategy;

import java.util.Comparator;
import java.util.List;

record Rider(String name, double distanceKm, int activeOrders, double rating) {}

interface AssignmentStrategy { Rider pick(List<Rider> riders); }

class NearestRider implements AssignmentStrategy {
    public Rider pick(List<Rider> riders) {
        return riders.stream().min(Comparator.comparingDouble(Rider::distanceKm)).orElseThrow();
    }
}

class LeastBusyRider implements AssignmentStrategy {
    public Rider pick(List<Rider> riders) {
        return riders.stream().min(Comparator.comparingInt(Rider::activeOrders)).orElseThrow();
    }
}

class HighestRatedRider implements AssignmentStrategy {
    public Rider pick(List<Rider> riders) {
        return riders.stream().max(Comparator.comparingDouble(Rider::rating)).orElseThrow();
    }
}

class Dispatcher {
    private AssignmentStrategy strategy;
    Dispatcher(AssignmentStrategy strategy) { this.strategy = strategy; }
    void setStrategy(AssignmentStrategy strategy) { this.strategy = strategy; }
    void assign(String orderId, List<Rider> riders) {
        System.out.println(orderId + " -> " + strategy.pick(riders).name());
    }
}

public class DeliveryAssignmentDemo {
    public static void main(String[] args) {
        List<Rider> riders = List.of(
                new Rider("Asha", 1.2, 3, 4.5),
                new Rider("Ravi", 3.5, 0, 4.2),
                new Rider("Meena", 2.8, 2, 4.9));
        Dispatcher dispatcher = new Dispatcher(new NearestRider());
        dispatcher.assign("ORD-1", riders);
        dispatcher.setStrategy(new LeastBusyRider());
        dispatcher.assign("ORD-2", riders);
        dispatcher.setStrategy(new HighestRatedRider());
        dispatcher.assign("ORD-3", riders);
    }
}
