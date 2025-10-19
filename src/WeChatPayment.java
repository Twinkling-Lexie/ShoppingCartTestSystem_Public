// 定义 WeChatPayment 类，实现 PaymentMethod 接口
public class WeChatPayment implements PaymentMethod {
    private double balance;

    public WeChatPayment(double balance) {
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

    @Override
    public String getMethodName() {
        return "WeChat Pay";
    }
}
