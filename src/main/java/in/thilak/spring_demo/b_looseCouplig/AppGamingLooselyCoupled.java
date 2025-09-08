package in.thilak.spring_demo.b_looseCouplig;

public class AppGamingLooselyCoupled {

    public static void main(String [] args) {

        var marioGame = new MarioGameLooselyCoupled();
        var superContraGame = new SuperContraLooselyCoupled();
        var gamingController = new GameControllerLooseCoupled(marioGame);
        gamingController.run();
        var gamingController2 = new GameControllerLooseCoupled(superContraGame);
        gamingController2.run();
        var pacMan = new PacManGame();
        var gamingConsolePacMan = new GameControllerLooseCoupled(pacMan);
        gamingConsolePacMan.run();
    }
}
