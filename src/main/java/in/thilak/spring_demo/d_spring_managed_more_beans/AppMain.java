package in.thilak.spring_demo.d_spring_managed_more_beans;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppMain {

    public static void main(String [] args) {

        var context = new AnnotationConfigApplicationContext(HellowWorldContext.class);
        System.out.println(context.getBean("name"));
        System.out.println(context.getBean("age"));
        System.out.println(context.getBean("person"));
        context.close();
    }

}
