public abstract class Mechanism implements Loggable {
    private final String name;
    private double position;
    private Motor motor;

    protected Mechanism(String name, Motor motor) {
        this.name = name;
        motor = motor;
        position = 0.0;
    }

    public String getName() {
        return name;
    }

    public double getPosition() {
        return position;
    }

    protected void setPosition(double position) {
        this.position = position;
    }

    public void setMotorSpeed(double speed) {
        motor.setSpeed(speed);
    }

    public double getMotorSpeed() {
        return motor.getSpeed();
    }

    public void stop() {
        motor.stop();
    }

    // Simulation-only shortcut: return to the initial state instantly.
    public void resetSimulation() {
        stop();
        setPosition(0.0);
    }

    public abstract void update();
}
