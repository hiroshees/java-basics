package chapter02;

public enum User {
  MICKY("micky", 20), MINNY("minny", 18), DONALD("donald", 19), DAIZY("daizy", 17);

  private final String name;
  private final int age;

  User(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public String getName() {
    return this.name;
  }

  public int getAge() {
    return this.age;
  }
}
