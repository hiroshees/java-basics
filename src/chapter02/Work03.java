package chapter02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// try-with-resources、ダイヤモンド演算子
public class Work03 {
  public static void main(String[] args) {
    // 右辺の型引数は <> で省略できる
    Map<String, List<Integer>> scores = new HashMap<>();
    scores.put("math", new ArrayList<>());
    scores.get("math").add(80);
    System.out.println(scores);

    try (Resource a = new Resource("A"); Resource b = new Resource("B")) {
      a.use();
      b.use();
      throw new IllegalStateException("処理中のエラー");
    } catch (IllegalStateException e) {
      System.out.println("catch: " + e.getMessage());
    } finally {
      System.out.println("finally");
    }
  }
}
