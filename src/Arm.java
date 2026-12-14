public class Arm extends Mechanism {
    private static final double MAX_ANGLE = 120.0;
    private static final double MAX_VELOCITY = 90.0; // degrees per second
    private static final double TIME_STEP = 0.1; // seconds

    public Arm() {
        super("Arm", new Motor());
    }

    // Simulate one time step. The controller calls this automatically.
    @Override
    public void update() {
        double change = getMotorSpeed() * MAX_VELOCITY * TIME_STEP;
        double nextPosition = position + change;
        setPosition(Math.max(0.0, Math.min(MAX_ANGLE, nextPosition)));
    }

    @Override
    public void printstatus() {
        System.out.printf("  %s: %6.2f deg | motor: %+5.2f%n",
                getName(), getPosition(), getMotorSpeed());
    }
}
