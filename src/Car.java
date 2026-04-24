public class Car {

    private Engine engine;
    private int speed = 0;
    private boolean running = false;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        if (running) {
            System.out.println("Car is running");
            return;
        }
        running = true;
        speed = 0;
        engine.onSpeedChanged(speed);
        System.out.println("Car is Running on " + engine.getType());
    }

    public void stop() {
        if (!running) {
            System.out.println("I'm Already Stopped mate!!");
            return;
        }
        if (speed != 0) {
            System.out.println("You Can't Stop ME: Speed must be 0.");
            return;
        }
        running = false;
        System.out.println("Car stopped");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("Start Me First!");
            return;
        }
        if (speed < 200) {
            speed += 20;
            engine.increaseSpeed();
            engine.onSpeedChanged(speed);
            advise();
        }
    }

    public void brake() {
        if (!running) {
            System.out.println("Start Me First:");
            return;
        }
        if (speed > 0) {
            speed -= 20;
            engine.decreaseSpeed();
            engine.onSpeedChanged(speed);
            advise();
        }
    }

    private void advise() {
        System.out.println("Car speed: " + speed +
                " **Engine: " + engine.getType() +
                " **Speed: " + engine.getSpeed() + " km/h");
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Engine replaced with " + engine.getType());
    }
}