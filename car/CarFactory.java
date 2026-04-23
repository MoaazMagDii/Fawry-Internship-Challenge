package car;

import engine.*;

public class CarFactory {

    private static Engine buildEngine(EngineType type) {
        return switch (type) {
            case GAS -> new GasEngine();
            case ELECTRIC -> new ElectricEngine();
            case HYBRID   -> new HybridEngine();
        };
    }

    public static Car createCar(EngineType type) {
        Engine engine = buildEngine(type);
        return new Car(engine);
    }

    public static void replaceEngine(Car car, EngineType newType) {
        Engine engine = buildEngine(newType);
        car.setEngine(engine);
    }
}
