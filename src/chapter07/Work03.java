package chapter07;

// テキストブロック
public class Work03 {
  public static void main(String[] args) {
    String sql = """
        SELECT id, name, price
        FROM products
        WHERE category = :category
        ORDER BY price DESC
        """;
    System.out.print(sql);

    String json = """
        {
          "name": "%s",
          "price": %d
        }
        """.formatted("coffee", 450);
    System.out.print(json);

    // 行末の \ は改行しない
    String oneLine = """
        Hello, \
        World""";
    System.out.println(oneLine);
  }
}
