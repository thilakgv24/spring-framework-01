package in.thilak.spring_demo.payment_method;

public class ProcessPayement {
    private PaymentOperation paymentOperation;

    public ProcessPayement(PaymentOperation paymentOperation) {
        this.paymentOperation = paymentOperation;
    }

    public void payAmount(int amount) {
        paymentOperation.pay(amount);
    }

}
