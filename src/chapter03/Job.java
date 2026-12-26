package chapter03;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // 実行時まで残す
@Target(ElementType.METHOD) // メソッドにだけ付けられる
public @interface Job {
  String value(); // @Job("...") と書ける

  int priority() default 5; // 省略時は 5
}
