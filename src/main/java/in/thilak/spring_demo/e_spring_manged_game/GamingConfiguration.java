package in.thilak.spring_demo.e_spring_manged_game;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.thilak.spring_demo.b_looseCouplig.GameControllerLooseCoupled;
import in.thilak.spring_demo.b_looseCouplig.GamingConsole;
import in.thilak.spring_demo.b_looseCouplig.PacManGame;

@Configuration
public class GamingConfiguration {

    @Bean
    public GamingConsole game() {
        return new PacManGame();
    }

    public GameControllerLooseCoupled gameRunner(GamingConsole game) {
        return new GameControllerLooseCoupled(game);
    }
}
