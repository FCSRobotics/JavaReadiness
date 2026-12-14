import java.util.HashMap;

public class Controller {
    private static final int MAX_STEPS = 200;
    private static final double TIME_STEP = 0.1; // seconds
    private final HashMap<String, Command> bindings = new HashMap<>();
    private final Mechanism[] mechanisms;
    private double axis = 0.5;

    public Controller(Mechanism... mechanisms) {
        this.mechanisms = mechanisms;
    }

    public void bind(String button, Command command) {
        bindings.put(button, command);
    }

    public void setAxis(double axis) {
        this.axis = Math.max(-1.0, Math.min(1.0, axis));
    }

    public double getAxis() {
        return axis;
    }

    public void press(String button) {
        Command command = bindings.get(button);
        if (command == null) {
            System.out.println("No command bound to " + button);
            return;
        }
        run(command);
    }

    // Simplified, synchronous command runner. No real-time delays.
    // One iteration = 0.1 seconds of simulated operation.
    private void run(Command command) {
        command.initialize();
        int steps = 0;

        while (!command.isFinished() && steps < MAX_STEPS) {
            command.execute();
            for (Mechanism mechanism : mechanisms) {
                mechanism.update();
            }
            steps++;
            System.out.printf("Time: %.1f s%n", steps * TIME_STEP);
            printStatus();
        }

        boolean interrupted = !command.isFinished();
        command.end(interrupted);
        System.out.println(interrupted ? "Command timed out." : "Command finished.");
        System.out.println("Final status:");
        printStatus();
    }

    private void printStatus() {
        for (Mechanism mechanism : mechanisms) {
            mechanism.printStatus();
        }
    }
}
