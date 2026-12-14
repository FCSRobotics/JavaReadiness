# FRC Programming Readiness Assessment
## Part 2 — Version 1: Arm and Elevator

### Overview

This robot has an arm mounted on an elevator. You will troubleshoot an existing Java codebase, create a command that coordinates the two mechanisms, and integrate your command into the robot's controller.

You are expected to navigate the existing code, use compiler messages, and run and test your program throughout the assessment. You may reference the existing classes and commands. Preserve the existing object-oriented architecture; do not make private fields public merely to bypass compiler errors.

### Getting started

Open this folder in VS Code as an ordinary Java project. Use JDK 17 or later. No vendor libraries or WPILib installation is needed. Run `RobotSim.java` using the Java extension, or use the following commands from the project folder in a terminal:

```sh
javac -d out src/*.java
java -cp out RobotSim
```

If your shell does not expand wildcards for `javac`, use your VS Code Java extension or compile all the files in `src` explicitly. Compile again after changes. The starter project intentionally does not compile.

## Task A — Troubleshoot the existing robot

There are intentional compilation and runtime/behavior problems in the supplied code. Correct them so the existing program works as intended. Do not rewrite the command runner or simulation model.

Once you can run the program, test the existing controls:

| Input | Expected behavior |
|---|---|
| `E` | Elevator moves toward 1.0 m, reaches within 0.05 m, and stops. The arm remains stationary. |
| `J` | Arm moves at the current joystick output for five simulation steps, then stops. Test after `E` so the elevator is raised. |
| `axis 0.5` | Sets simulated joystick output to 0.5. |
| `axis -0.5` | Sets simulated joystick output to -0.5. Try jogging the arm in the opposite direction. |
| `R` | Instantly resets both mechanisms to 0 and stops both motors. |
| `help` | Lists controls. |
| `quit` | Exits the simulator. |

The default joystick output is 0.5. A positive motor output increases position, and a negative output decreases position. Outputs are limited to -1.0 through +1.0. The arm is limited to 0–120 degrees and the elevator to 0–2.0 meters. The program should compile and these diagnostic controls should work before you begin Task B.

## Task B — Write a coordinated scoring command

The arm is mounted on the elevator. If the arm extends too early, it could collide with the robot frame. Your job is to write a reusable `ScoreCommand` that coordinates the two mechanisms while respecting this clearance requirement.

Complete `ScoreCommand.java`. The command lifecycle methods have been provided as empty stubs. You are responsible for the instance variables, constructor, and command behavior. Refer to `MoveElevatorCommand.java` for an example of a working command.

Your command must:

1. Accept an `Arm`, an `Elevator`, a target height (meters), and a target angle (degrees), in that order, through its constructor.
2. Begin moving the elevator toward its target. The arm must remain stopped until the elevator's **current measured height** is at least 0.75 m.
3. Once the elevator reaches the clearance height, move the arm toward its target while continuing to move the elevator toward its own target. Do not wait for the elevator to reach its final target before beginning arm motion.
4. Control the two mechanisms independently. Each must stop when it is within its own tolerance, even if the other mechanism still needs to move. Use a height tolerance of 0.05 m and an angle tolerance of 2 degrees. Your command should also be able to move in the negative direction when the measured position is above its target in the safe scoring region.
5. Finish only when **both** mechanisms are within their respective tolerances.
6. Stop both motors when the command ends, whether it finishes normally or is interrupted.

For this assessment, assume the scoring command starts from the stowed configuration (reset with `R` before each scoring test). The requested target heights are safely above the clearance height. You do not need to implement a stowing sequence, arbitrary collision avoidance, or a real robot controller.

The recommended motor outputs when moving are 0.5 for the elevator and 0.4 for the arm, with the appropriate sign. These work with the simulation's time steps and tolerances. Other outputs are acceptable if they satisfy the requirements reliably.

### How the simulation works

The controller already implements a simplified command lifecycle. When a bound button is pressed:

1. `initialize()` is called once.
2. As long as the command has not finished, `execute()` is called and the simulator updates both mechanism positions.
3. The simulator prints their positions and motor outputs after each step, then checks whether the command is finished again.
4. `end(interrupted)` is called once at completion or after a 200-step timeout.

Each iteration represents 0.1 seconds of simulated time. There are no real-time delays. At full output the elevator moves at 1 m/s and the arm at 90 degrees/s. At half output they move at half those rates. The subsystem classes perform those calculations and clamp positions to their physical ranges.

**Do not write a time-step loop, call `update()` from your command, directly set simulated positions, or use `Thread.sleep()`.** Your command should decide motor outputs for the current iteration; the controller handles the simulation.

## Task C — Controller bindings and lambdas

Modify `RobotSim.java` to implement these button bindings. Use the existing command objects and lambda patterns where appropriate.

| Button | Required behavior |
|---|---|
| `A` | Run your scoring command at 1.0 m and 45 degrees. |
| `B` | Run your scoring command at 1.5 m and 75 degrees. |
| `X` | Use a single `RunCommand` with a multiline lambda to stop both motors. |
| `Y` | Use a single `RunCommand` with a multiline lambda to print both mechanisms' statuses. |
| `K` | Use the supplied `JogCommand` to jog the elevator using a `DoubleSupplier` that reads the current simulated joystick value. |

The controller runs one command at a time, synchronously. `X` is a stop-both binding that can be invoked when the simulator is idle; it does not asynchronously interrupt another command. The runner handles timeout interruptions automatically.

## Task D — Test and explain your solution

- Run `R`, then `A`. Verify the arm stays at 0 degrees until the elevator reaches clearance. Confirm that both mechanisms finish within tolerance and stop.
- Run `R`, then `B` and perform the same checks. Confirm both commands use the same reusable class.
- Press `X` and `Y`. Verify both actions are performed.
- Run `R`, then `axis 0.8`, then `K`. The elevator should reach 0.4 m. Change to `axis -0.4` and press `K` again; the elevator should return to 0.2 m. The motor should stop after each jog.
- Be prepared to explain how your command uses the two objects, when `execute()` runs, why both target checks are needed, and why a lambda or `DoubleSupplier` is useful here.

Your final positions do not have to be exactly equal to the requested positions; they must fall within the specified tolerances. The simulator's console output is your primary troubleshooting tool.
