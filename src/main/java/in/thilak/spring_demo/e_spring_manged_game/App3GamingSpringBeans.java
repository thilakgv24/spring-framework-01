package in.thilak.spring_demo.e_spring_manged_game;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.thilak.spring_demo.b_looseCouplig.GameControllerLooseCoupled;

public class App3GamingSpringBeans {

    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(GamingConfiguration.class)) {
            context.getBean(GameControllerLooseCoupled.class).run();;
        }
    }
}
