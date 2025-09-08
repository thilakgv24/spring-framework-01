package in.thilak.spring_demo.payment_method.springBean;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.thilak.spring_demo.payment_method.CardPayment;
import in.thilak.spring_demo.payment_method.PaymentOperation;
import in.thilak.spring_demo.payment_method.ProcessPayement;
import in.thilak.spring_demo.payment_method.UPIPayment;

@Configuration
public class PaymentConfiguration {

    @Bean(name = "upiPayment")
    public PaymentOperation paymentOperationUPI() {
        return new UPIPayment();
    }

    @Bean(name = "cardPayment")
    public PaymentOperation paymentOperationCard() {
        return new CardPayment();
    }

    @Bean(name = "pay")
    public ProcessPayement processPayement(PaymentOperation upiPayment) {
        return new ProcessPayement(upiPayment);
    }
}
