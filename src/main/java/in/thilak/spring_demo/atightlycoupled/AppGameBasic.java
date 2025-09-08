package in.thilak.spring_demo.atightlycoupled;

public class AppGameBasic {

    public static void main(String [] args) {

        var marioGame = new MarioGame();
        var gameRunner = new GameRunner(marioGame);
        gameRunner.run();


    }
}

