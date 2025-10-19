// 定义接口PaymentMethod
public interface PaymentMethod {
    boolean pay(double amount);
    String getMethodName();
}
