public class RunCommand implements Command {
    private final Runnable action;
    private boolean finished;

    public RunCommand(Runnable action) {
        this.action = action;
    }

    @Override
    public void initialize() {
        finished = false;
    }

    @Override
    public void execute() {
        action.run();
        finished = true;
    }

    @Override
    public boolean isFinished() {
        return finished;
    }

    @Override
    public void end(boolean interrupted) {
    }
}
