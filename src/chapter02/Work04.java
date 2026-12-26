package chapter02;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

// Path / Files
public class Work04 {
  public static void main(String[] args) throws IOException {
    Path dir = Path.of("data", "chapter02");
    Files.createDirectories(dir);
    Path file = dir.resolve("menu.csv");

    // 書き込み（上書き）と追記
    Files.write(file, List.of("コーヒー,450", "紅茶,400"));
    Files.writeString(file, "ケーキ,500\n", StandardOpenOption.APPEND);

    System.out.println(file.getFileName() + " exists=" + Files.exists(file));

    // 1. まとめて読む（小さいファイル向き）
    for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
      System.out.println(line);
    }

    // 2. BufferedReader で 1 行ずつ
    try (BufferedReader reader = Files.newBufferedReader(file)) {
      String line;
      while ((line = reader.readLine()) != null) {
        System.out.println("> " + line);
      }
    }

    // 3. Stream で読む（close が必要）
    try (Stream<String> lines = Files.lines(file)) {
      int total = lines.mapToInt(l -> Integer.parseInt(l.split(",")[1])).sum();
      System.out.println("total = " + total);
    }
  }
}
