package chapter05;

import java.util.List;

// flatMap
public class Work04 {
  public static void main(String[] args) {
    List<List<String>> orders =
        List.of(List.of("コーヒー", "ケーキ"), List.of("紅茶"), List.of("コーヒー", "サンドイッチ"));

    // map だと入れ子のまま
    System.out.println(orders.stream().map(List::size).toList());

    // flatMap は入れ子を 1 段ほどく
    List<String> all = orders.stream().flatMap(List::stream).toList();
    System.out.println(all);
    System.out.println(all.stream().distinct().toList());
  }
}
