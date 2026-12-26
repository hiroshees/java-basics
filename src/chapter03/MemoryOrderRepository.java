package chapter03;

import java.util.ArrayList;
import java.util.List;

@Component
public class MemoryOrderRepository implements OrderRepository {
  private final List<String> items = new ArrayList<>();

  @Override
  public int save(String item) {
    items.add(item);
    return items.size();
  }

  public void show() {
    System.out.println(items);
  }
}
