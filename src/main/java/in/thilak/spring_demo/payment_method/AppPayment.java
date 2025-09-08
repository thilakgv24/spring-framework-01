package in.thilak.spring_demo.payment_method;

public class AppPayment {

    public static void main(String[] args) {
        ProcessPayement processPayement = new ProcessPayement(new UPIPayment());
        ProcessPayement processPayement2 = new ProcessPayement(new CardPayment());
        processPayement.payAmount(1000);
        processPayement2.payAmount(2000);
    }
}
