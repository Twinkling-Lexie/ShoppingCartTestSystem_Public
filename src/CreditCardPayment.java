// 创建CreditCardPayment类，实现接口 PaymentMethod
public class CreditCardPayment implements PaymentMethod {
    // 私有成员变量
    private double balance;

    // 构造函数
    public CreditCardPayment(double balance) {
        this.balance = balance;
    }

    // 重写接口方法：付款操作
    @Override
    public boolean pay(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // 重写接口方法：返回支付方式名称
    @Override
    public String getMethodName() {
        return "Credit Card";
    }
}
