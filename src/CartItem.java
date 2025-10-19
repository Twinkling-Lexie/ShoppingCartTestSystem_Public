// 定义类CartItem 购物车的条目
public class CartItem {
    // 定义成员变量 product产品，quantity 购买数量
    private Product product;
    private int quantity;

    // CartItem的构造方法
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // 定义类中的方法
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() {
        return product.getPrice();
    }
}
