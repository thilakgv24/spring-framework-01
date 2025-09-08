package in.thilak.spring_demo.atightlycoupled;

public class GameRunner {

    MarioGame marioGame;
    SuperContraGame superContraGame;
    public GameRunner(MarioGame marioGame) {
        this.marioGame = marioGame;
    }

    public GameRunner(SuperContraGame superContraGame) {
        this.superContraGame = superContraGame;
    }

    public void run() {
        System.out.println("Running Mario game" + this.marioGame);
        this.marioGame.up();
        this.marioGame.down();
        this.marioGame.left();
        this.marioGame.right();
    }

}
