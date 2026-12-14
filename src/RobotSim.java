import java.util.Scanner;

public class RobotSim {
    public static void main(String[] args) {
        Arm arm = new Arm();
        Elevator elevator = new Elevator();
        Controller controller = new Controller(elevator, arm);

        // Existing examples and diagnostic controls.
        controller.bind("E", new MoveElevatorCommand(elevator, 1.0));
        controller.bind("J", new JogCommand(arm, () -> controller.getAxis()));
        controller.bind("R", new RunCommand(() -> {
            arm.resetSimulation();
            elevator.resetSimulation();
        }));

        // Add assessment button bindings here.

        printHelp();
        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.equalsIgnoreCase("quit")) {
                    break;
                } else if (line.equalsIgnoreCase("help")) {
                    printHelp();
                } else if (line.toLowerCase().startsWith("axis ")) {
                    try {
                        double value = Double.parseDouble(line.substring(5).trim());
                        if (!Double.isFinite(value) || value < -1.0 || value > 1.0) {
                            System.out.println("Axis must be between -1.0 and 1.0.");
                        } else {
                            controller.setAxis(value);
                            System.out.println("Axis: " + controller.getAxis());
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Usage: axis 0.5");
                    }
                } else if (!line.isEmpty()) {
                    controller.press(line.toUpperCase());
                }
                System.out.print("> ");
            }
        }
    }

    private static void printHelp() {
        System.out.println("""
                RobotSim controls
                  E - move elevator to 1.0 m (diagnostic)
                  J - jog arm for 0.5 simulated seconds (diagnostic)
                  R - reset both mechanisms to stowed positions
                  A - score at 1.0 m and 45 deg
                  B - score at 1.5 m and 75 deg
                  X - stop both mechanisms
                  Y - print both mechanism statuses
                  K - jog elevator for 0.5 simulated seconds
                  axis <value> - change joystick value (-1.0 to 1.0)
                  help - show controls
                  quit - exit
                """);
        System.out.print("> ");
    }
}
