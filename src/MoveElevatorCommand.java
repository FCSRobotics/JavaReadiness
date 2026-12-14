public class MoveElevatorCommand implements Command {
    private static final double TOLERANCE = 0.05; // meters
    private static final double SPEED = 0.5;

    private final Elevator elevator;
    private final double targetHeight;

    public MoveElevatorCommand(Elevator elevator, double targetHeight) {
        this.elevator = elevator;
        this.targetHeight = targetHeight;
    }

    @Override
    public void initialize() {
        elevator.stop();
    }

    @Override
    public void execute() {
        double error = targetHeight - elevator.getPosition();

        if (error > TOLERANCE) {
            elevator.setMotorSpeed(SPEED);
        } else if (error < -TOLERANCE) {
            elevator.setMotorSpeed(-SPEED);
        } else {
            elevator.stop();
        }
    }

    @Override
    public boolean isFinished() {
        return Math.abs(targetHeight - elevator.getPosition()) <= TOLERANCE;
    }

    @Override
    public void end(boolean interrupted) {
        elevator.stop();
    }
}
