package chapter09;

// 簡易版 @Transactional
public class Work03 {
  public static void main(String[] args) {
    AccountService target = new AccountServiceImpl();
    AccountService service = TransactionProxy.wrap(target, AccountService.class);

    System.out.println(service.getClass().getSimpleName()); // Proxy のクラス

    service.deposit(100);
    try {
      service.deposit(-1);
    } catch (IllegalArgumentException e) {
      System.out.println("呼び出し元: " + e.getMessage());
    }
    service.show(); // @Tx がないので素通し
  }
}
