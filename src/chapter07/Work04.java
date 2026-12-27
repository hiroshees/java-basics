package chapter07;

// String の追加メソッド
public class Work04 {
    public static void main(String[] args) {
        String blank = " \u3000 "; // 半角と全角の空白
        System.out.println(blank.isEmpty());
        System.out.println(blank.isBlank());

        String name = "\u3000佐藤 ";
        System.out.println("[" + name.trim() + "]");   // 全角空白は残る
        System.out.println("[" + name.strip() + "]");  // 全角空白も除く
        System.out.println("[" + name.stripLeading() + "]");
        System.out.println("[" + name.stripTrailing() + "]");

        System.out.println("-".repeat(10));
        "a\nb\nc".lines().map(String::toUpperCase).forEach(System.out::println);
        System.out.println("%s: %,d円".formatted("合計", 3150));
    }
}
