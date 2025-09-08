package in.thilak.spring_demo.c_spring_managed;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppSpringManaged {

    public static void main (String [] args) {
        // Launch the spring context
        var context = new AnnotationConfigApplicationContext(HelloWorldConfiguration.class);


        // 3. Retrieving the beans managd by the Spring
        System.out.println(context.getBean("getName"));
        context.close();


    }
}
