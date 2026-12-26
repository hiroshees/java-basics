package chapter03;

import java.util.ArrayList;

// 簡易 DI コンテナ
public class Work03 {
  public static void main(String[] args) {
    MiniContainer container = new MiniContainer(MemoryOrderRepository.class, OrderService.class);

    OrderService service = container.get(OrderService.class);
    service.order("コーヒー");
    service.order("ケーキ");

    // 同じインスタンスが返る
    System.out.println(service == container.get(OrderService.class));

    MemoryOrderRepository mor = container.get(MemoryOrderRepository.class);
    mor.save("Apple");
    mor.save("Orange");

    mor.show();

  }
}
