package in.thilak.spring_demo.b_looseCouplig;

public class SuperContraLooselyCoupled implements GamingConsole{
@Override
    public void up() {
        System.out.println("up");
    }

    @Override
    public void down() {
        System.out.println("sit down");
    }

    @Override
    public void left() {
        System.out.println("go back");
    }

    @Override
    public void right() {
        System.out.println("shoot a bullet");
    }
}
