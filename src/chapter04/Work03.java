package chapter04;

import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Supplier;

// メソッド参照
public class Work03 {
  public static void main(String[] args) {
    // 1. static メソッド: s -> Integer.parseInt(s)
    Function<String, Integer> parse = Integer::parseInt;

    // 2. 特定のインスタンス: s -> System.out.println(s)
    List.of("A", "B").forEach(System.out::println);

    // 3. 引数のインスタンス: (a, b) -> a.equalsIgnoreCase(b)
    BiPredicate<String, String> same = String::equalsIgnoreCase;

    // 4. コンストラクタ: () -> new StringBuilder()
    Supplier<StringBuilder> factory = StringBuilder::new;

    System.out.println(parse.apply("100") + 1);
    System.out.println(same.test("java", "JAVA"));
    System.out.println(factory.get().append("new!").append("aaa").append("bbb"));
  }
}
