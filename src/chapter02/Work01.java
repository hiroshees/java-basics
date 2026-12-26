package chapter02;

import java.util.EnumMap;
import java.util.Map;

// enum
public class Work01 {
  public static void main(String[] args) {
    for (Category c : Category.values()) {
      System.out.println(c.ordinal() + " " + c.name() + " " + c.getLabel() + " " + c.withTax(1000));
    }

    Category food = Category.valueOf("FOOD"); // 文字列 -> enum
    System.out.println(food == Category.FOOD); // enum は == で比較できる

    Map<Category, Integer> stock = new EnumMap<>(Category.class);
    stock.put(Category.GOODS, 5);
    stock.put(Category.DRINK, 20);
    System.out.println(stock); // 定義した順に並ぶ

    for (User user : User.values()) {
      System.out.println(user.getName() + " / " + user.getAge());
    }

    Map<User, Integer> stock2 = new EnumMap<>(User.class);
    stock2.put(User.MICKY, 2);
    stock2.put(User.MINNY, 1);
    System.out.println(stock2);
  }
}
