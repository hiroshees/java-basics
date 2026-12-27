package chapter09;

// マルチキャッチと独自例外
public class Work02 {
  public static void main(String[] args) {
    String[] inputs = {"3", "abc", null, "100"};

    for (String input : inputs) {
      try {
        order(input);
      } catch (NumberFormatException | NullPointerException e) { // マルチキャッチ
        System.out.println("入力エラー: " + e.getClass().getSimpleName());
      } catch (OutOfStockException e) {
        System.out.println(e.getMessage() + "（不足 " + e.getShortage() + "）");
      }
    }
  }

  static void order(String input) {
    int quantity = Integer.parseInt(input.strip());
    int stock = 10;
    if (quantity > stock) {
      throw new OutOfStockException(quantity - stock);
    }
    System.out.println(quantity + "個 受付");
  }
}
