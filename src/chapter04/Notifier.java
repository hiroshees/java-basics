package chapter04;

@FunctionalInterface
public interface Notifier {
    void send(String message); // 抽象メソッドは 1 つ

    default void sendError(String message) { // 実装を持てる
        send("[ERROR] " + message);
    }

    default Notifier andThen(Notifier next) {
        return message -> {
            send(message);
            next.send(message);
        };
    }

    static Notifier silent() { // インターフェース名で呼ぶ
        return message -> { };
    }
}
