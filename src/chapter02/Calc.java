package chapter02;

public class Calc {
  public static int sum(int... numbers) { // numbers は int[] として扱う
    int total = 0;
    for (int n : numbers) {
      total += n;
    }
    return total;
  }
}
