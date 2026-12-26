package chapter04;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// 匿名クラスからラムダ式へ
public class Work01 {
  public static void main(String[] args) {
    List<String> names = new ArrayList<>(List.of("banana", "fig", "apple"));

    // 匿名クラス
    names.sort(new Comparator<String>() {
      @Override
      public int compare(String a, String b) {
        return a.length() - b.length();
      }
    });
    System.out.println(names);

    // ラムダ式（型と return を省略）
    names.sort((a, b) -> a.compareTo(b));
    System.out.println(names);

    // 引数なし、複数行
    Runnable task = () -> {
      System.out.println("start");
      System.out.println("end");
    };
    task.run();

    // 外側の変数は、値を変えないものだけ使える
    String prefix = "> ";
    names.forEach(name -> System.out.println(prefix + name));

    List<String> colors = new ArrayList<>(List.of("red", "blue", "green", "yellow"));
    System.out.println(colors);
    colors.sort((a, b) -> a.compareTo(b));
    System.out.println(colors);

    List<Integer> size = colors.stream().map((a) -> a.length()).toList();
    System.out.println(size);

    List<String> colors2 = colors.stream().map(c -> c.toUpperCase()).toList();
    System.out.println(colors2);
  }
}
