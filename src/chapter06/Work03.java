package chapter06;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

// 書式変換
public class Work03 {
  public static void main(String[] args) {
    LocalDateTime dateTime = LocalDateTime.of(2026, 12, 27, 22, 5);
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd(E) HH:mm", Locale.JAPAN);

    System.out.println(dateTime.format(formatter)); // 日時 -> 文字列
    System.out.println(dateTime); // ISO 8601

    LocalDate parsed = LocalDate.parse("2027-01-03"); // ISO 形式は書式指定不要
    System.out.println(parsed.plusWeeks(1));

    DateTimeFormatter slash = DateTimeFormatter.ofPattern("yyyy/MM/dd");
    System.out.println(LocalDate.parse("2027/01/03", slash));

    try {
      LocalDate.parse("2027-02-30");
    } catch (DateTimeParseException e) {
      System.out.println("不正な日付: " + e.getParsedString());
    }
  }
}
