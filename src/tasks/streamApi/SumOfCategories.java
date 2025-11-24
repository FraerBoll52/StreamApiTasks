package tasks.streamApi;

import tasks.Product;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SumOfCategories {
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("laptop", "electronics", 1000.0),
                new Product("phone", "electronics", 500.0),
                new Product("book", "education", 50.0),
                new Product("pen", "education", 5.0)
        );
        Map<String, Double> result = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.summingDouble(Product::getPrice)));
        System.out.println(result);
    }
}
