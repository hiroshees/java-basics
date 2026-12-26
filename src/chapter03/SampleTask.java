package chapter03;

public class SampleTask {
  @Job("バックアップ")
  public void backup() {
    System.out.println("backup 実行");
  }

  @Job(value = "集計", priority = 1)
  public void report() {
    System.out.println("report 実行");
  }

  public void helper() {
    System.out.println("helper 実行");
  }
}
