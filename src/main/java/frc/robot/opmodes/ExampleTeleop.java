package frc.robot.opmodes;

import frc.robot.Constants;
import frc.robot.Robot;
import frc.robot.commands.ExampleCommand;
import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Teleop;

/**
 * The driver-controlled OpMode. {@code @Teleop} puts it in Driver Station's Teleop list.
 *
 * <p>The constructor runs when it's picked in Driver Station. That's where buttons get connected to
 * commands. These button bindings only last while this OpMode is selected.
 */
@Teleop(name = "Example Teleop")
public class ExampleTeleop implements OpMode {

  public ExampleTeleop(Robot robot) {
    // Hold the bottom face button (A on Xbox): run ExampleCommand.
    // Letting go cancels it, and its onExit() stops the motor.
    robot
        .driverController
        .faceDown()
        .whileTrue(new ExampleCommand(robot.example, Constants.Example.COMMAND_VELOCITY_RPS));
  }
}
