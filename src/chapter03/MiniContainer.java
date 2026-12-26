package chapter03;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MiniContainer {
  private final List<Class<?>> components;
  private final Map<Class<?>, Object> instances = new HashMap<>();

  public MiniContainer(Class<?>... classes) {
    this.components =
        Arrays.stream(classes).filter(c -> c.isAnnotationPresent(Component.class)).toList();
  }

  public <T> T get(Class<T> type) {
    // 要求された型に代入できるクラスを探す
    Class<?> impl = components.stream().filter(type::isAssignableFrom).findFirst()
        .orElseThrow(() -> new IllegalArgumentException("未登録: " + type.getName()));

    Object instance = instances.get(impl);
    if (instance == null) {
      instance = create(impl);
      instances.put(impl, instance);
    }
    return type.cast(instance);
  }

  private Object create(Class<?> impl) {
    try {
      Constructor<?> constructor = impl.getConstructors()[0];
      // 引数の型を見て、先に部品を用意する（再帰）
      Object[] args = Arrays.stream(constructor.getParameterTypes()).map(this::get).toArray();
      return constructor.newInstance(args);
    } catch (ReflectiveOperationException e) {
      throw new IllegalStateException("生成に失敗: " + impl.getName(), e);
    }
  }
}
