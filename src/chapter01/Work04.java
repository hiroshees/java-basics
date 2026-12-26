package chapter01;

import java.util.ArrayList;
import java.util.List;

public class Work04 {
  @SuppressWarnings({"unchecked", "rawtypes"})
  public static void main(String[] args) {
    List<String> strings = new ArrayList<>();
    List<Integer> integers = new ArrayList<>();

    // 実行時のクラスはどちらも ArrayList
    System.out.println(strings.getClass() == integers.getClass());

    // raw 型を使うと、チェックをすり抜けられる
    List raw = strings;
    raw.add(100);
    System.out.println("追加はできた: size = " + strings.size());

    try {
      String s = strings.get(0); // 取り出すときに失敗する
      System.out.println(s);
    } catch (ClassCastException e) {
      System.out.println("ClassCastException が発生");
    }
  }
}
