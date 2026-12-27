package chapter09;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// 検査例外と非検査例外
public class Work01 {
  public static void main(String[] args) {
    // 非検査例外（RuntimeException 系）: catch は任意
    try {
      Integer.parseInt("abc");
    } catch (NumberFormatException e) {
      System.out.println("数値ではありません");
    }

    // 検査例外: catch か throws が必須
    try {
      read(Path.of("no-such-file.txt"));
    } catch (IOException e) {
      System.out.println("読めません: " + e.getClass().getSimpleName());
    }

    // 検査例外を非検査例外に包み直す（原因は残す）
    try {
      readUnchecked(Path.of("no-such-file.txt"));
    } catch (IllegalStateException e) {
      System.out.println(e.getMessage() + " / 原因=" + e.getCause().getClass().getSimpleName());
    }
  }

  static String read(Path path) throws IOException {
    return Files.readString(path);
  }

  static String readUnchecked(Path path) {
    try {
      return read(path);
    } catch (IOException e) {
      throw new IllegalStateException("読み込み失敗", e);
    }
  }
}
