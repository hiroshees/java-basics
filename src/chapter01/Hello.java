// package chapter01;

// public class Work01 {
// public static void main(String[] args) {
// String text = "Hello, Chapter01 Work01";
// System.out.println(text);
// }
// }

// フォーマットとチェックスタ入りのテスト

// package chapter01;

// import java.util.List;

// public class Hello {
// public static void main(String[] args) {
// int myValue = 1;
// if (myValue > 0) {
// System.out.println("Hello, Java!");
// List<String> names = List.of("Java");
// System.out.println(names);
// }
// }
// }

package chapter01;

public class Hello {
  public static void main(String[] args) {
    String a = "java";
    if (a.equals("java")) {
      System.out.println("same");
    }
    try {
      Integer.parseInt("x");
    } catch (NumberFormatException e) {
      System.out.println(e);
    }
  }
}
