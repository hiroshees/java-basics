package chapter05;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// groupingBy
public class Work03 {
  public static void main(String[] args) {
    List<Product> products = Product.samples();

    // 分類ごとのリスト
    Map<String, List<Product>> byCategory =
        products.stream().collect(Collectors.groupingBy(Product::category));
    byCategory.forEach((k, v) -> System.out.println(k + " " + v.size() + "件"));

    // 分類ごとの合計（LinkedHashMap で出現順を保つ）
    Map<String, Integer> totals = products.stream().collect(Collectors.groupingBy(Product::category,
        LinkedHashMap::new, Collectors.summingInt(Product::price)));
    System.out.println(totals);

    // 名前から商品を引く Map
    Map<String, Product> byName =
        products.stream().collect(Collectors.toMap(Product::name, Function.identity()));
    System.out.println(byName.get("ケーキ"));
  }
}
