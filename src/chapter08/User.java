package chapter08;

public record User(String name, int age) {
  public User { // コンパクトコンストラクタ（入力チェックに使う）
    if (name.isBlank()) {
      throw new IllegalArgumentException("名前は必須です");
    }
  }

  public User withAge(int newAge) {
    return new User(name, newAge);
  }
}
