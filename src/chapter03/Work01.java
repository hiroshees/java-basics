package chapter03;

// 自作アノテーション
public class Work01 {
  public static void main(String[] args) {
    SampleTask task = new SampleTask();
    task.backup();
    task.report();
    // アノテーションを付けただけでは、動きは何も変わらない
  }
}
