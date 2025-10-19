// 定义Product类
public class Product {
    // 成员变量（用来表示商品的信息）
    private String id;
    private String name;
    private double price;
    private boolean discountEligible;

    // 构造函数
    public Product(String id, String name, double price, boolean discountEligible) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discountEligible = discountEligible;
    }

    // Getter方法
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isDiscountEligible() { return discountEligible; }
}
