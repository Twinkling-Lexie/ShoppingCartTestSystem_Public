import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartCalculatorTest_Task1 {

    private ShoppingCartCalculator cart;
    private Product discountedProduct;
    private Product nonDiscountedProduct;

    @BeforeEach
    public void setUp() {
        cart = new ShoppingCartCalculator();
        discountedProduct = new Product("001", "DiscountedPen", 100.0, true);
        nonDiscountedProduct = new Product("002", "RegularPen", 100.0, false);
    }

    // T1: 打折商品 + 微信支付 => 成功
    @Test
    public void test_Discounted_WeChatPay_Success() {
        cart.addItem(discountedProduct, 1);
        cart.addItem(discountedProduct, 2); // 总价 300 * 0.9 = 270 < 600
//        boolean result = cart.checkout(weChatPay(600));
        boolean result = cart.checkout(new WeChatPayment(600));
        assertTrue(result);
    }

    // T2: 非打折商品 + 信用卡支付 => 成功
    @Test
    public void test_NonDiscounted_CreditCardPay_Success() {
        cart.addItem(nonDiscountedProduct, 1); // 100
        boolean result = cart.checkout(new CreditCardPayment(150));
        assertTrue(result);
    }

    // T3: 非打折商品 + 0元商品 => total = 0 => 失败
    @Test
    public void test_ZeroTotal_Fail() {
        Product freeProduct = new Product("003", "FreeItem", 0.0, false);
        cart.addItem(freeProduct, 1);
        boolean result = cart.checkout(new CreditCardPayment(10));
        assertFalse(result);
    }

    // T4: 非打折商品 + 打折商品 + 总价超过存款 => 失败
    @Test
    public void test_TotalExceedsLimit_Fail() {
        Product expensiveProduct = new Product("004", "Luxury", 11000.0, false);
        cart.addItem(expensiveProduct, 1);
        Product ProductEarring = new Product("005", "Ear-ring", 100.0, true);
        cart.addItem(ProductEarring, 1);
        boolean result = cart.checkout(new CreditCardPayment(10000));
        assertFalse(result);
    }

    // T5: 支付方式为 null => 失败
    @Test
    public void test_NullPaymentMethod_Fail() {
        cart.addItem(nonDiscountedProduct, 1);
        boolean result = cart.checkout(null);
        assertFalse(result);
    }

    // T6：cart.cartItems中不含内容--购物车中没有商品 => 失败
    @Test
    public void test_CheckoutWithEmptyCart_ShouldFail() {
        ShoppingCartCalculator cart;
        cart = new ShoppingCartCalculator();
        PaymentMethod payment = new WeChatPayment(100);
        // 不添加任何商品
        boolean result = cart.checkout(payment);

        assertFalse(result); // 应该失败，因为购物车是空的
    }
}