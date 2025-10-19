import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartCalculatorTest_Task3 {

    private final Product sampleProduct = new Product("001", "pen" , 100.0, false);

    // ========= 针对 if (paymentMethod != null && !cartItems.isEmpty() && total > 0) 的 PC 测试 =========

    @Test // T1: A=T, B=T, C=T
    public void test_AllTrue() {
        ShoppingCartCalculator cart = new ShoppingCartCalculator();
        cart.addItem(sampleProduct, 1);
        cart.addItem(sampleProduct, 1);
        WeChatPayment weChatPayment = new WeChatPayment(400);
        boolean result = cart.checkout(weChatPayment); // 支付方式有效，商品非空，价格为100>0
        assertTrue(result); // P = true
    }

    @Test // T2: A=F, B=T, C=T
    public void test_PaymentNull() {
        ShoppingCartCalculator cart = new ShoppingCartCalculator();
        cart.addItem(sampleProduct, 1);
        boolean result = cart.checkout(null); // paymentMethod = null
        assertFalse(result); // P = false
    }

    @Test // T3: A=T, B=F, C=T
    public void test_EmptyCart() {
        ShoppingCartCalculator cart = new ShoppingCartCalculator(); // empty cart
        boolean result = cart.checkout(new WeChatPayment(200));
        assertFalse(result); // P = false
    }

    @Test // T4: A=T, B=T, C=F
    public void test_TotalZero() {
        ShoppingCartCalculator cart = new ShoppingCartCalculator();
        cart.addItem(new Product("002","Free", 0.0, false), 1); // total = 0
        boolean result = cart.checkout(new WeChatPayment(200));
        assertFalse(result); // P = false
    }

    @Test // cart.cartItems中不含内容--购物车中没有商品
    public void test_CheckoutWithEmptyCart_ShouldFail() {
        ShoppingCartCalculator cart;
        cart = new ShoppingCartCalculator();
        PaymentMethod payment = new WeChatPayment(100);
        // 不添加任何商品
        boolean result = cart.checkout(payment);

        assertFalse(result); // 应该失败，因为购物车是空的
    }


    // ========= 针对 if (success) 的 PC 测试 =========

    // T6: success = true
    @Test
    public void test_PaymentSuccess() {
        ShoppingCartCalculator cart = new ShoppingCartCalculator();
        cart.addItem(new Product("003","Ear-ring", 100.0, false), 1);
        boolean result = cart.checkout(new WeChatPayment(1000));
        assertTrue(result);
    }

    // T7: success = false
    @Test
    public void test_PaymentFailure() {
        ShoppingCartCalculator cart = new ShoppingCartCalculator();
        cart.addItem(new Product("004","necklace", 100.0, true),3);
        boolean result = cart.checkout(new CreditCardPayment(10));
        assertFalse(result);
    }
}
