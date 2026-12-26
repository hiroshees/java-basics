package chapter02;

import static chapter02.Calc.sum;
import static java.lang.Math.max;

import java.util.ArrayList;
import java.util.List;

// 可変長引数、オートボクシング、static import
public class Work02 {
  public static void main(String[] args) {
    System.out.println(sum());
    System.out.println(sum(1, 2, 3));
    System.out.println(sum(new int[] {4, 5}));
    System.out.println(max(10, 20)); // Math. を省略

    // Integer 同士の == は参照の比較
    Integer a = 127, b = 127;
    Integer c = 128, d = 128;
    System.out.println(a == b); // 通常 true（キャッシュ）
    System.out.println(c == d); // 通常 false
    System.out.println(c.equals(d)); // true

    // remove の落とし穴
    List<Integer> list = new ArrayList<>(List.of(10, 20, 30));
    list.remove(1); // 位置 1 を削除
    list.remove(Integer.valueOf(30)); // 値 30 を削除
    System.out.println(list);

    // null を基本型に変換すると例外
    Integer empty = null;
    try {
      int x = empty;
      System.out.println(x);
    } catch (NullPointerException e) {
      System.out.println("NullPointerException が発生");
    }
  }
}
