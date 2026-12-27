package chapter08;

import java.util.List;

// sealed
public class Work03 {
  public static void main(String[] args) {
    List<Payment> payments = List.of(new Cash(500), new Card(1200, "1234"), new Point(100));

    for (Payment p : payments) {
      System.out.println(p.getClass().getSimpleName() + " " + p.amount());
    }
    System.out.println(Payment.class.isSealed());
  }
}
