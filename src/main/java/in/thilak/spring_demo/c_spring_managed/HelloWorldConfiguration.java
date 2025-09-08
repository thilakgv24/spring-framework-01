package in.thilak.spring_demo.c_spring_managed;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HelloWorldConfiguration {

    @Bean
    public String getName() {
        return "sachin";
    }
}
