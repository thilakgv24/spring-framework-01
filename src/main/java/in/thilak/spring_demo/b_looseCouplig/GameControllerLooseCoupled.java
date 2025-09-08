package in.thilak.spring_demo.b_looseCouplig;

public class GameControllerLooseCoupled {

    private GamingConsole gamingConsole;

    public GameControllerLooseCoupled(GamingConsole gamingConsole) {
        this.gamingConsole = gamingConsole;
    }

    public void run() {
        System.out.println("runnning game: " + this.gamingConsole.getClass().getName());
        try{
        this.gamingConsole.up();
        this.gamingConsole.down();
        this.gamingConsole.left();
        this.gamingConsole.right();
        }catch (UnsupportedOperationException r) {
            System.out.println("getting Excepton" + r.getMessage());
        }
    }


}
