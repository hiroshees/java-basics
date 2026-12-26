package chapter04;

// default / static メソッド
public class Work04 {
  public static void main(String[] args) {
    Notifier console = message -> System.out.println("console: " + message);

    console.send("起動しました");
    console.sendError("接続失敗");

    Notifier quiet = Notifier.silent();
    quiet.send("これは表示されない");

    Notifier both = console.andThen(message -> System.out.println("log: " + message));
    both.send("保存しました");
  }
}
