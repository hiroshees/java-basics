package chapter09;

public class AccountServiceImpl implements AccountService {
    private int balance;

    @Override
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("金額が不正です");
        }
        balance += amount;
        System.out.println("入金 " + amount);
    }

    @Override
    public void show() {
        System.out.println("残高 " + balance);
    }
}
