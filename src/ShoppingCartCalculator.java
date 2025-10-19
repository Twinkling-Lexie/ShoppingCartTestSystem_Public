import java.util.*;

// 定义ShoppingCartCalculator类
public class ShoppingCartCalculator {
    // 成员变量
    public Map<String, CartItem> cartItems = new HashMap<>();
    private double total = 0.0;

    // addItem方法：添加商品
    public void addItem(Product product, int quantity) {
        if (cartItems.containsKey(product.getId())) {
            CartItem item = cartItems.get(product.getId());
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cartItems.put(product.getId(), new CartItem(product, quantity));
        }
    }

    // checkout方法：结账
    public boolean checkout(PaymentMethod paymentMethod) {
        // 计算总价
        for (CartItem item : cartItems.values()) {
            if(item.getProduct().isDiscountEligible()){
                // 如果有折扣，统一为九折
                total += 0.9 * item.getQuantity() * item.getPrice();
            }else {
                // 无折扣时
                total += item.getQuantity() * item.getPrice();
            }
        }

        // System.out.println(cartItems.size());
        // 包含 3 个子句的判断（用于软件测试谓词/子句覆盖分析）
        if (paymentMethod != null &&
                cartItems.size() > 0 &&
                total > 0
        ) {
            boolean success = paymentMethod.pay(total);
            if (success) {
                cartItems.clear();
                System.out.println("Checkout successful. Total paid: " + total);
                return true;
            } else {
                System.out.println("Payment failed.");
                return false;
            }

        }else{
            System.out.println("Cannot proceed with checkout: Invalid payment or cart state.");
            return false;
        }
    }
}
