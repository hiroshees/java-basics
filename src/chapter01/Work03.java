package chapter01;

import java.util.ArrayList;
import java.util.List;

public class Work03 {
  public static void main(String[] args) {
    List<Integer> ints = List.of(3, 9, 5);
    List<Double> doubles = List.of(1.5, 2.5);

    System.out.println("max = " + NumberUtil.max(ints));
    System.out.println("sum = " + NumberUtil.sum(ints));
    System.out.println("sum = " + NumberUtil.sum(doubles));

    List<Number> numbers = new ArrayList<>();
    NumberUtil.fill(numbers);
    System.out.println(numbers);
  }
}
