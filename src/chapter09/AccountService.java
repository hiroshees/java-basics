package chapter09;

public interface AccountService {
    @Tx
    void deposit(int amount);

    void show();
}
