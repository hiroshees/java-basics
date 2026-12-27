package chapter06;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

// 日付と時刻の計算
public class Work02 {
  public static void main(String[] args) {
    LocalDate start = LocalDate.of(2026, 12, 26);
    LocalDate end = LocalDate.of(2027, 1, 3);

    start.plusDays(1); // 戻り値を使わないと何も変わらない（不変）
    System.out.println(start);
    System.out.println(start.plusDays(1));
    System.out.println(start.getDayOfWeek());
    System.out.println(ChronoUnit.DAYS.between(start, end) + "日");
    System.out.println(Period.between(start, end));
    System.out.println(start.isBefore(end));
    System.out.println(start.with(TemporalAdjusters.lastDayOfMonth()));

    LocalDateTime from = start.atTime(20, 0);
    LocalDateTime to = start.atTime(22, 30);
    System.out.println(Duration.between(from, to).toMinutes() + "分");

    // タイムゾーン付き
    ZonedDateTime tokyo = from.atZone(ZoneId.of("Asia/Tokyo"));
    System.out.println(tokyo);
    System.out.println(tokyo.toInstant()); // UTC
    System.out.println(LocalDate.now(ZoneId.of("Asia/Tokyo")));
  }
}
