package spartan.example.Design.Patterns.Strategy;

import java.util.Comparator;
import java.util.List;

record Product(String name, int price, double rating) {}

interface SortStrategy { Comparator<Product> comparator(); }

class PriceLowToHigh implements SortStrategy {
    public Comparator<Product> comparator() { return Comparator.comparingInt(Product::price); }
}

class TopRated implements SortStrategy {
    public Comparator<Product> comparator() {
        return Comparator.comparingDouble(Product::rating).reversed();
    }
}

public class ProductSortingDemo {
    static void show(List<Product> products, SortStrategy strategy) {
        System.out.println(products.stream().sorted(strategy.comparator()).toList());
    }

    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("Keyboard", 1499, 4.6),
                new Product("Cable", 199, 4.0),
                new Product("Mouse", 599, 4.3));
        show(products, new PriceLowToHigh());
        show(products, new TopRated());
    }
}
