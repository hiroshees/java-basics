package chapter07;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

// List.of と var
public class Work01 {
  public static void main(String[] args) {
    var names = List.of("sato", "suzuki"); // 変更できないリスト
    var codes = Set.of(1, 2, 3);
    var prices = Map.of("coffee", 450, "tea", 400);

    System.out.println(names);
    System.out.println(codes.contains(2));
    System.out.println(prices.get("tea"));

    try {
      names.add("tanaka");
    } catch (UnsupportedOperationException e) {
      System.out.println("追加できません");
    }

    var copy = new ArrayList<>(names); // 変更したいときはコピー
    copy.add("tanaka");
    System.out.println(copy);

    for (var entry : prices.entrySet()) { // Map の順序は保証されない
      System.out.println(entry.getKey() + "=" + entry.getValue());
    }
  }
}
