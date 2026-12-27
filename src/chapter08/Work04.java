package chapter08;

import java.util.List;

// switch のパターンマッチングとレコードパターン
public class Work04 {
  public static void main(String[] args) {
    List<Payment> payments =
        List.of(new Cash(500), new Card(1200, "1234"), new Card(20000, "9999"), new Point(100));

    for (Payment p : payments) {
      System.out.println(describe(p));
    }
  }

  static String describe(Payment payment) {
    // Payment は sealed なので、全部書けば default は不要
    return switch (payment) {
      case Cash(int amount) -> "現金 " + amount;
      case Card(int amount, String last4) when amount >= 10000 -> "高額カード " + amount + " (" + last4
          + ")";
      case Card(int amount, var last4) -> "カード " + amount + " (" + last4 + ")";
      case Point p -> "ポイント " + p.amount();
    };
  }
}
