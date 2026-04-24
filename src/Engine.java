public interface Engine {
    void increaseSpeed();
    void decreaseSpeed();
    int getSpeed();
    String getType();
    void onSpeedChanged(int carSpeed);
}