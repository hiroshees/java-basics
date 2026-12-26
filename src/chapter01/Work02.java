package chapter01;

import java.util.List;

public class Work02 {
  public static void main(String[] args) {
    String s = ListUtil.first(List.of("A", "B", "C"));
    Integer n = ListUtil.first(List.of(10, 20, 30));
    System.out.println(s + " " + n);

    List<String> repeated = ListUtil.repeat("Hi", 3);
    System.out.println(repeated);

    List<Integer> repeated2 = ListUtil.repeat(10, 5);
    System.out.println(repeated2);
  }
}
