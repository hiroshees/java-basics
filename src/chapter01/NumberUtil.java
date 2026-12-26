package chapter01;

import java.util.List;

public class NumberUtil {
  // 境界型: T は比較できる型に限る
  public static <T extends Comparable<? super T>> T max(List<T> list) {
    T max = list.get(0);
    for (T item : list) {
      if (item.compareTo(max) > 0) {
        max = item;
      }
    }
    return max;
  }

  // 上限ワイルドカード: 読み取る側
  public static double sum(List<? extends Number> list) {
    double total = 0;
    for (Number n : list) {
      total += n.doubleValue();
    }
    return total;
  }

  // 下限ワイルドカード: 書き込む側
  public static void fill(List<? super Integer> list) {
    for (int i = 1; i <= 3; i++) {
      list.add(i);
    }
  }
}
