package chapter04;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

// 標準の関数型インターフェース
public class Work02 {
  public static void main(String[] args) {
    Function<String, Integer> length = s -> s.length(); // T -> R
    Predicate<Integer> isEven = n -> n % 2 == 0; // T -> boolean
    Consumer<String> printer = s -> System.out.println("[" + s + "]"); // T -> なし
    Supplier<String> greeting = () -> "Hello"; // なし -> T
    UnaryOperator<String> upper = s -> s.toUpperCase(); // T -> T
    BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b; // T, U -> R

    System.out.println(length.apply("Java"));
    System.out.println(isEven.test(4));
    printer.accept(greeting.get());
    System.out.println(upper.apply("spring"));
    System.out.println(add.apply(2, 3));

    // 組み合わせ
    System.out.println(isEven.negate().test(4));
    System.out.println(length.andThen(n -> n * 10).apply("Java"));

    // 自作の関数型インターフェース
    PriceRule member = price -> price * 90 / 100;
    System.out.println(pay(1000, member));
    System.out.println(pay(1000, price -> price - 100)); // 処理を引数で渡す
  }

  static int pay(int price, PriceRule rule) {
    return rule.apply(price);
  }
}
