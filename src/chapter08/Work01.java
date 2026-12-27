package chapter08;

// record
public class Work01 {
  public static void main(String[] args) {
    User a = new User("sato", 30);
    User b = new User("sato", 30);

    System.out.println(a.name() + " " + a.age()); // getXxx ではない
    System.out.println(a); // toString は自動生成
    System.out.println(a.equals(b)); // 値で比較
    System.out.println(a == b); // 別インスタンス

    User older = a.withAge(31); // 変更せず、新しく作る
    System.out.println(older);

    try {
      new User("", 20);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }

    User micky = new User("Micky", 20);
    System.out.println(micky.name() + " / " + micky.age());

    User minny = new User("Minny", 18);
    System.out.println(minny.name() + " / " + minny.age());
  }
}
