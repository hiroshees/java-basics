package chapter06;

import java.util.Map;
import java.util.Optional;

// Optional
public class Work01 {
  private static final Map<Integer, String> USERS = Map.of(1, "sato", 2, "suzuki");

  static Optional<String> findById(int id) {
    return Optional.ofNullable(USERS.get(id)); // null なら空の Optional
  }

  static String guestName() {
    System.out.println("guestName が呼ばれた");
    return "guest";
  }

  public static void main(String[] args) {
    System.out.println(findById(1));
    System.out.println(findById(9));

    System.out.println(findById(1).map(String::toUpperCase).orElse("なし"));
    findById(2).ifPresent(name -> System.out.println("found " + name));
    findById(9).ifPresentOrElse(System.out::println, () -> System.out.println("見つかりません"));

    System.out.println("--- orElse ---");
    System.out.println(findById(1).orElse(guestName())); // 値があっても呼ばれる
    System.out.println("--- orElseGet ---");
    System.out.println(findById(1).orElseGet(Work01::guestName)); // 空のときだけ呼ばれる

    try {
      findById(9).orElseThrow(() -> new IllegalArgumentException("ID 9 はありません"));
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}
