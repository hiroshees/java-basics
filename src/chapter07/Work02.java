package chapter07;

// 文字列の switch と switch 式
public class Work02 {
  public static void main(String[] args) {
    String command = "stop";

    // 従来の switch 文（break が必要）
    switch (command) {
      case "start":
        System.out.println("開始");
        break;
      case "stop":
        System.out.println("停止");
        break;
      default:
        System.out.println("不明");
    }

    // switch 式（値を返す。break 不要）
    String message = switch (command) {
      case "start", "restart" -> "開始します";
      case "stop" -> "停止します";
      default -> "不明なコマンド";
    };
    System.out.println(message);

    // ブロックで書くときは yield で返す
    int code = switch (command) {
      case "start" -> 1;
      case "stop" -> {
        System.out.println("後処理");
        yield 2;
      }
      default -> 0;
    };
    System.out.println(code);
  }
}
