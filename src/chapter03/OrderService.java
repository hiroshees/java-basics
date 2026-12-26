package chapter03;

@Component
public class OrderService {
  private final OrderRepository repository;

  // 必要なものはコンストラクタで受け取る（自分で new しない）
  public OrderService(OrderRepository repository) {
    this.repository = repository;
  }

  public void order(String item) {
    int count = repository.save(item);
    System.out.println(item + " を受付（" + count + " 件目）");
  }
}
