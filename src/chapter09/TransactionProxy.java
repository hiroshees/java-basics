package chapter09;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;

public class TransactionProxy {
    public static <T> T wrap(T target, Class<T> type) {
        Object proxy = Proxy.newProxyInstance(
                type.getClassLoader(),
                new Class<?>[] {type},
                (self, method, args) -> { // proxy のメソッドを呼ぶと、ここに来る
                    boolean tx = method.isAnnotationPresent(Tx.class);
                    if (tx) {
                        System.out.println("BEGIN");
                    }
                    try {
                        Object result = method.invoke(target, args);
                        if (tx) {
                            System.out.println("COMMIT");
                        }
                        return result;
                    } catch (InvocationTargetException e) {
                        Throwable cause = e.getCause(); // 本来の例外
                        if (tx) {
                            boolean rollback = cause instanceof RuntimeException
                                    || cause instanceof Error;
                            System.out.println(rollback ? "ROLLBACK" : "COMMIT");
                        }
                        throw cause;
                    }
                });
        return type.cast(proxy);
    }
}
