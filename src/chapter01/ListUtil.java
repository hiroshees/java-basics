package chapter01;

import java.util.ArrayList;
import java.util.List;

public class ListUtil {
  public static <T> T first(List<T> list) {
    return list.get(0);
  }

  public static <T> List<T> repeat(T value, int times) {
    List<T> result = new ArrayList<>();
    for (int i = 0; i < times; i++) {
      result.add(value);
    }
    return result;
  }
}
