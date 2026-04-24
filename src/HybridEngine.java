public class HybridEngine implements Engine {

    private GasEngine gas = new GasEngine();
    private ElectricEngine electric = new ElectricEngine();
    private int carSpeed = 0;

    @Override
    public void increaseSpeed() {
        getActiveEngine().increaseSpeed();
    }

    @Override
    public void decreaseSpeed() {
        getActiveEngine().decreaseSpeed();
    }

    @Override
    public int getSpeed() {
        return getActiveEngine().getSpeed();
    }

    @Override
    public String getType() {
        if (carSpeed < 50) return "Hybrid(electric)";
        return "Hybrid(Gas)";
    }

    @Override
    public void onSpeedChanged(int carSpeed) {
        this.carSpeed = carSpeed;
        getActiveEngine().onSpeedChanged(carSpeed);
    }

    private Engine getActiveEngine() {
        if (carSpeed < 50) return electric;
        return gas;
    }
}