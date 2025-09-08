package in.thilak.spring_demo.payment_method.springBean;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.thilak.spring_demo.payment_method.PaymentOperation;
import in.thilak.spring_demo.payment_method.ProcessPayement;

public class AppPaymnetSpring {

    public static void main(String[] args) {
        try(var paymentContext = 
        new AnnotationConfigApplicationContext(PaymentConfiguration.class)) {
            ((PaymentOperation) paymentContext.getBean("upiPayment")).pay(1000);
            ((PaymentOperation) paymentContext.getBean("cardPayment")).pay(2000);

            //prcess Payment Bean
            ((ProcessPayement) paymentContext.getBean("pay")).payAmount(3000);
        }
    }
}
