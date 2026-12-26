package chapter02;

public class Resource implements AutoCloseable {
  private final String name;

  public Resource(String name) {
    this.name = name;
    System.out.println("open " + name);
  }

  public void use() {
    System.out.println("use " + name);
  }

  @Override
  public void close() { // try を抜けるときに自動で呼ばれる
    System.out.println("close " + name);
  }
}
