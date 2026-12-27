package chapter08;

// 実装できる型を permits に書いたものだけに制限する
public sealed interface Payment permits Cash, Card, Point {
  int amount();
}
