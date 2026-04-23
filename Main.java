import car.*;


public class Main {

    public static void main(String[] args) {

        System.out.println("Gas Car");
        Car gasCar = CarFactory.createCar(EngineType.GAS);
        gasCar.start();
        gasCar.accelerate();   // 20
        gasCar.accelerate();   // 40
        gasCar.brake();        // 20
        gasCar.brake();        // 0
        gasCar.stop();
        System.out.println("\n");
      

        System.out.println("Electric Car");
        Car electricCar = CarFactory.createCar(EngineType.ELECTRIC);
        electricCar.start();
        electricCar.accelerate(); // 20
        electricCar.accelerate(); // 40
        electricCar.brake();      // 20
        electricCar.stop();       //failed to stop because speed is not 0
        electricCar.brake();      // 0
        electricCar.stop();
        System.out.println("\n");
       

        System.out.println("Hybrid Car");
        Car hybridCar = CarFactory.createCar(EngineType.HYBRID);
        hybridCar.start();
        hybridCar.accelerate(); // 20   Electric
        hybridCar.accelerate(); // 40   Electric
        hybridCar.accelerate(); // 60   switches to Gas
        hybridCar.accelerate(); // 80   Gas
        hybridCar.brake();      // 60   Gas
        hybridCar.brake();      // 40   switches back to Electric
        hybridCar.brake();      // 20   Electric
        hybridCar.brake();      // 0    Electric
        hybridCar.stop();
        System.out.println("\n");


        System.out.println("Engine Replacement");
        Car swapCar = CarFactory.createCar(EngineType.GAS);
        CarFactory.replaceEngine(swapCar, EngineType.HYBRID);


        System.out.println("Maximum speed");
        Car fastCar = CarFactory.createCar(EngineType.GAS);
        fastCar.start();
        for (int i = 0; i < 13; i++) fastCar.accelerate(); // 10 × 20 = 200, then stays at 200
    }
}
