public class Main {
    public static void main(String[] args) {

        System.out.println("@@@@/////HYBRIDE/////@@@@\n");
        Car car = CarFactory.createCar("hybrid");
        test(car);

        System.out.println("\n");

        System.out.println("----Switch Engines ----\n");
        System.out.println("@@@@/////GAS/////@@@@\n");
        CarFactory.replaceEngine(car, "gas");
        test(car);

        System.out.println("\n");

        System.out.println("----Switch Engines ----\n");
        System.out.println("@@@@/////Electric/////@@@@\n");
        CarFactory.replaceEngine(car, "electric");
        test(car);
    }


    private static void test(Car car) {
        car.start();
        car.accelerate();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.brake();
        System.out.println("Still Moving: I Can't Control The Adrenaline");
        car.stop();
        car.brake();
        car.stop();
    }

}