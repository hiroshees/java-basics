package chapter05;

import java.util.List;

// record は chapter08 で扱う。ここでは「値を持つだけのクラス」と考えればよい
public record Product(String name, String category, int price) {
  public static List<Product> samples() {
    return List.of(new Product("コーヒー", "DRINK", 450), new Product("紅茶", "DRINK", 400),
        new Product("サンドイッチ", "FOOD", 600), new Product("ケーキ", "FOOD", 500),
        new Product("マグカップ", "GOODS", 1200));
  }
}
