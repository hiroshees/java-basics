package chapter04;

@FunctionalInterface // 抽象メソッドが 1 つだけであることを保証する
public interface PriceRule {
  int apply(int price);
}
