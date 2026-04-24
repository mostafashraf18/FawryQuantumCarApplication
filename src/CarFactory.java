public class CarFactory {

    public static Car createCar(String type) {
        switch (type.toLowerCase()) {
            case "gas":
                return new Car(new GasEngine());
            case "electric":
                return new Car(new ElectricEngine());
            case "hybrid":
                return new Car(new HybridEngine());
            default:
                throw new IllegalArgumentException("We didn't Invent that yet: " + type);
        }
    }

    public static void replaceEngine(Car car, String type) {
        switch (type.toLowerCase()) {
            case "gas":
                car.setEngine(new GasEngine());
                break;
            case "electric":
                car.setEngine(new ElectricEngine());
                break;
            case "hybrid":
                car.setEngine(new HybridEngine());
                break;
            default:
                throw new IllegalArgumentException("We didn't Invent that yet: " + type);
        }
    }
}