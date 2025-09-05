package streams;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Streams1 {
    public static void main(String[] args) {
        record Product(int num, String name) {}
        List<Product> productList = Arrays.asList(new Product(23, "potatoes"),
                new Product(14, "orange"), new Product(13, "lemon"),
                new Product(23, "bread"), new Product(13, "sugar"));

        // String collector = productList.stream().map(Product::name).collect(Collectors.joining(", ","[","]"));
        // int sum = productList.stream().mapToInt(Product::num).sum();
        int sum = productList.stream().collect(Collectors.summingInt(Product::num));
        System.out.println(sum);
    }
}
