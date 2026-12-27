package chapter09;

public class OutOfStockException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final int shortage;

    public OutOfStockException(int shortage) {
        super("在庫が足りません");
        this.shortage = shortage;
    }

    public int getShortage() {
        return shortage;
    }
}
