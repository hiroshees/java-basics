package chapter01;

public class Work01 {
  public static void main(String[] args) {
    Box<String> nameBox = new Box<>("Java");
    Box<Integer> numberBox = new Box<>(25);

    String name = nameBox.get(); // キャスト不要
    int number = numberBox.get(); // Integer -> int に自動変換
    System.out.println(name + " " + number);

    // nameBox.set(100); // コンパイルエラー

    Pair<String, Integer> price = new Pair<>("コーヒー", 450);
    System.out.println(price.getKey() + " = " + price.getValue());

    Pair<String, String> user = new Pair<>("Micky", "USA");
    System.out.println(user.getKey() + user.getValue());
  }
}
