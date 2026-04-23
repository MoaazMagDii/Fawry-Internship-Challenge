package car;

import engine.*;

public class Car {
    private static final int MAX_SPEED = 200;
    private static final int MIN_SPEED = 0;
    private static final int SPEED_STEP = 20;

    private Engine engine;
    private int speed = 0;


    Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {

        this.engine = engine;
        System.out.println("Engine replaced.\n");
    }

    public void start() {
        speed = 0;
        engine.start();
    }

    public void stop() {
        if (speed != 0) {
            System.out.println("Cannot stop speed must be 0 first. Current speed: " + speed + "\n");
            return;
        }
        engine.stop();
    }

    public void accelerate() {

        if (speed >= MAX_SPEED) {
            System.out.println("Already at max speed");
            return;
        }

        speed = Math.min(speed + SPEED_STEP, MAX_SPEED);
        engine.setSpeed(speed);
    }

    public void brake() {
        speed = Math.max(speed - SPEED_STEP, MIN_SPEED);
        engine.setSpeed(speed);
    }

    public int getSpeed() {
        return speed;
    }

    public Engine getEngine() {
        return engine;
    }
}
