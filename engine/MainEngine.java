package engine;

public class MainEngine implements Engine {
    protected int speed = 0;

    @Override
    public void start() {
        this.speed = 0;
        System.out.println("Engine started.");
    }

    @Override
    public void stop() {
        this.speed = 0;
        System.out.println("Engine stopped.");
    }

    @Override
    public void increase() {
        if (speed < 200) speed++;
        System.out.println("Internal speed increased to " + speed);
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
        System.out.println("Internal speed decreased to " + speed);
    }


    @Override
    public void setSpeed(int speed) {
        this.speed = speed;
        System.out.println("Speed updated to " + speed);
    }
}
