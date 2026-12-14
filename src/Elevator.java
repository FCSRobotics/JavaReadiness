public class Elevator extends Mechanism {
    private static final double MAX_HEIGHT = 2.0;
    private static final double MAX_VELOCITY = 1.0; // meters per second
    private static final double TIME_STEP = 0.1; // seconds

    public Elevator() {
        super("Elevator", new Motor());
    }

    // Simulate one time step. The controller calls this automatically.
    @Override
    public void update(double timeStep) {
        double change = getMotorSpeed() * MAX_VELOCITY * TIME_STEP;
        double nextPosition = getPosition() + change;
        setPosition(Math.max(0.0, Math.min(MAX_HEIGHT, nextPosition)));
    }

    @Override
    public void printStatus() {
        System.out.printf("  %s: %6.3f m   | motor: %+5.2f%n",
                getName(), getPosition(), getMotorSpeed());
    }
}
