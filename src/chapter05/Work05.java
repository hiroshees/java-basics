package chapter05;

import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

// Collectors.joining、String.join、StringJoiner
public class Work05 {
  public static void main(String[] args) {
    // 文字列のリストをつなぐだけなら String.join
    System.out.println(String.join(", ", List.of("a", "b", "c")));

    // 変換しながらつなぐなら joining（区切り、前、後）
    String text =
        Product.samples().stream().map(Product::name).collect(Collectors.joining(" / ", "[", "]"));
    System.out.println(text);

    // ループで少しずつ足すなら StringJoiner
    StringJoiner joiner = new StringJoiner(",", "{", "}");
    joiner.setEmptyValue("なし");
    System.out.println(joiner);
    joiner.add("x").add("y");
    System.out.println(joiner);
  }
}
