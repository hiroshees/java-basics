package chapter05;

import java.util.List;

// filter と map
public class Work01 {
  public static void main(String[] args) {
    List<String> names = Product.samples().stream().filter(p -> p.price() >= 500) // 絞り込み
        .map(Product::name) // 変換
        .toList(); // 終端操作
    System.out.println(names);

    // 終端操作がないと、途中の処理は動かない
    var stream = Product.samples().stream().peek(p -> System.out.println("確認: " + p.name()))
        .filter(p -> p.category().equals("FOOD"));
    System.out.println("--- ここから実行 ---");
    System.out.println(stream.findFirst().map(Product::name).orElse("なし"));

    List<Integer> prices = List.of(100, 200, 300, 400); // [100, 200, 300, 400]
    System.out.println(prices);

    // 300
    // 400
    prices.stream().filter(p -> p > 200).forEach(System.out::println);

    List<Integer> prices2 = prices.stream().map(p -> p * 2).toList();
    System.out.println(prices2);

    prices.forEach(p -> System.out.println(p * 2));

    prices.stream().map(p -> p * 2).forEach(System.out::println);
  }
}
