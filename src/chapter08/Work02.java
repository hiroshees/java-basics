package chapter08;

// instanceof のパターンマッチング
public class Work02 {
  public static void main(String[] args) {
    print("Java");
    print(42);
    print(-1);
    print(null);
  }

  static void print(Object value) {
    // 型の判定と変数への代入を同時に行う（キャスト不要）
    if (value instanceof String s) {
      System.out.println("文字列 長さ=" + s.length());
    } else if (value instanceof Integer n && n > 0) {
      System.out.println("正の整数 " + (n + 1));
    } else {
      System.out.println("その他 " + value);
    }
  }
}
