package in.thilak.spring_demo.payment_method;

public class UPIPayment implements PaymentOperation {

    @Override
    public void pay(int amount) {
        System.out.println("Paid using UPI: " + amount);
    }

}
