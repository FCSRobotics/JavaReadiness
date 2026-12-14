import java.util.function.DoubleSupplier;

// Runs a mechanism at the supplied motor output for five simulation steps.
public class JogCommand implements Command {
    private final Mechanism mechanism;
    private final DoubleSupplier speedSupplier;
    private int steps;

    public JogCommand(Mechanism mechanism, DoubleSupplier speedSupplier) {
        this.mechanism = mechanism;
        this.speedSupplier = speedSupplier;
    }

    @Override
    public void initialize() {
        steps = 0;
        mechanism.stop();
    }

    @Override
    public void execute() {
        mechanism.setMotorSpeed(speedSupplier.getAsDouble());
        steps++;
    }

    @Override
    public boolean isFinished() {
        return steps >= 5;
    }

    @Override
    public void end(boolean interrupted) {
        mechanism.stop();
    }
}
