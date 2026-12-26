package chapter03;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

// リフレクションで読み取る
public class Work02 {
  public static void main(String[] args) throws Exception {
    Class<SampleTask> clazz = SampleTask.class;
    SampleTask task = clazz.getDeclaredConstructor().newInstance();

    Method[] methods = clazz.getDeclaredMethods();
    // 取得順は保証されないので、名前で並べる
    Arrays.sort(methods, Comparator.comparing(Method::getName));

    for (Method method : methods) {
      Job job = method.getAnnotation(Job.class);
      if (job == null) {
        continue; // @Job がないメソッドは対象外
      }
      System.out.println(method.getName() + ": " + job.value() + " priority=" + job.priority());
      method.invoke(task); // 名前を直接書かずに呼び出す
    }
  }
}
