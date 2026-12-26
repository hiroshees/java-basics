package chapter02;

public enum Category {
  DRINK("飲み物", 10), FOOD("食べ物", 10), GOODS("雑貨", 10);

  private final String label;
  private final int taxRate;

  Category(String label, int taxRate) {
    this.label = label;
    this.taxRate = taxRate;
  }

  public String getLabel() {
    return label;
  }

  public int withTax(int price) {
    return price * (100 + taxRate) / 100;
  }
}
