package engine;

public class HybridEngine implements Engine {

    private final ElectricEngine electricEngine;
    private final GasEngine gasEngine;
    private Engine activeEngine;
    private int speed = 0;

    public HybridEngine() {
        this.electricEngine = new ElectricEngine();
        this.gasEngine = new GasEngine();
        this.activeEngine = electricEngine; // default at speed 0
    }

    @Override
    public void start() {
        speed = 0;
        activeEngine = electricEngine;
        activeEngine.start();
        System.out.println("Started on ElectricEngine.");
    }

    @Override
    public void stop() {
        speed = 0;
        activeEngine.stop();
        System.out.println("All engines stopped.");
    }

    @Override
    public void setSpeed(int newSpeed) {
        this.speed = newSpeed;
        Engine targetEngine = newSpeed < 50 ? electricEngine : gasEngine;

        if (targetEngine != activeEngine) {

            activeEngine.stop();
            activeEngine = targetEngine;
            System.out.println("Switched to " + (activeEngine instanceof ElectricEngine ? "ElectricEngine." : "GasEngine."));
            activeEngine.start();

        }

        activeEngine.setSpeed(newSpeed);
    }

    @Override
    public void increase() {
        activeEngine.increase();
    }

    @Override
    public void decrease() {
        activeEngine.decrease();
    }
}
