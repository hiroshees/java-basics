package chapter05;

import java.util.Comparator;
import java.util.List;

// 集約とソート
public class Work02 {
  public static void main(String[] args) {
    List<Product> products = Product.samples();

    System.out.println(products.stream().mapToInt(Product::price).sum());
    System.out.println(products.stream().mapToInt(Product::price).average().orElse(0));
    System.out.println(products.stream().anyMatch(p -> p.price() > 1000));
    System.out.println(products.stream().allMatch(p -> p.price() > 500));
    System.out.println(products.stream().reduce(0, (acc, p) -> acc + p.price(), Integer::sum));

    products.stream().sorted(Comparator.comparing(Product::price).reversed()).limit(3)
        .forEach(System.out::println);

    List<Integer> prices = List.of(10, 20, 30, 40);
    int total = prices.stream().mapToInt(p -> p).sum();
    System.out.println(total);

    double average = prices.stream().mapToInt(p -> p).average().orElse(0);
    System.out.println(average);

  }
}
