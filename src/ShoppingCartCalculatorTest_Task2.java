import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartCalculatorTest_Task2 {

    private ShoppingCartCalculator cart;
    private Product discountProduct;
    private Product noDiscountProduct;
    private Product freeProduct;

    @BeforeEach
    public void setUp() {
        cart = new ShoppingCartCalculator();
        discountProduct = new Product("001", "Pen", 10.0, true);
        noDiscountProduct = new Product("002", "Notebook", 20.0, false);
        freeProduct = new Product("003", "Free", 0.0, false);
    }

    /**
     * 主路径1：正常结账流程，商品有折扣，支付成功（WeChat）
     * 反复添加商品
     * 路径：开始 → for循环 → 判断折扣 → 计算total → 判断四条件成立 → pay()成功 → 清空购物车 → 成功返回
     */
    @Test
    public void testCheckout_Discounted_WeChat_Success() {
        cart.addItem(discountProduct, 1); // 1 x 10 = 9.0
        cart.addItem(discountProduct, 2);
        PaymentMethod payment = new WeChatPayment(100);
        boolean result = cart.checkout(payment);
        assertTrue(result);
    }

    /**
     * 主路径2：正常结账流程，商品无折扣，支付成功（CreditCard）
     * 路径：开始 → for循环 → 判断无折扣 → 计算total → 判断四条件成立 → pay()成功 → 清空购物车 → 成功返回
     */
    @Test
    public void testCheckout_NoDiscount_CreditCard_Success() {
        cart.addItem(noDiscountProduct, 1); // 1 x 20 = 20.0
        PaymentMethod payment = new CreditCardPayment(100);
        boolean result = cart.checkout(payment);
        assertTrue(result);
    }

    /**
     * 主路径3：支付失败（WeChat）
     * 路径：开始 → for循环 → 判断折扣/无折扣 → 计算total → 判断四条件成立 → pay()失败 → 打印失败 → 返回false
     */
    @Test
    public void testCheckout_PaymentFails() {
        cart.addItem(noDiscountProduct, 1); // 20.0
        PaymentMethod payment = new WeChatPayment(10); // 不够
        boolean result = cart.checkout(payment);
        assertFalse(result);
    }

    /**
     * 主路径4：paymentMethod == null
     * 路径：开始 → for循环 → 判断折扣 → 计算total → 条件不成立（null）→ 失败返回
     */
    @Test
    public void testCheckout_NullPaymentMethod() {
        cart.addItem(noDiscountProduct, 1);
        boolean result = cart.checkout(null);
        assertFalse(result);
    }

    /**
     * 主路径5：购物车中有免费物品，total = 0
     * 路径：开始 → for循环不执行 → total==0 → fail
     */
    @Test
    public void testCheckout_EmptyCart() {
        cart.addItem(freeProduct, 1);
        PaymentMethod payment = new WeChatPayment(100);
        boolean result = cart.checkout(payment);
        assertFalse(result);
    }

    /**
     * 主路径6：购物车为空
     * 路径：开始 → for循环不执行 → total==0 → fail
     */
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
