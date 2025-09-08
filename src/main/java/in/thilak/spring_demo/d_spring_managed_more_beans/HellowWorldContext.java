package in.thilak.spring_demo.d_spring_managed_more_beans;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

record Person(String name, int age) {}
// introduces in java 16,
// Eliminates verobisty in creaing Bena
// it will provide pulic access method, constructor, get and setters, equals, tostring, hashcode

@Configuration
public class HellowWorldContext {

    @Bean
    public String name() {
        return "sachin";
    }

    @Bean
    public int age() {
        return 16;
    }

    @Bean
    public Person person() {
        return new Person("sachin", 16);
    }

}
