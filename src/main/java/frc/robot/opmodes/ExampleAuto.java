package frc.robot.opmodes;

import static org.wpilib.units.Units.Seconds;

import frc.robot.Constants;
import frc.robot.Robot;
import frc.robot.commands.ExampleCommand;
import org.wpilib.command3.Scheduler;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.OpMode;

/**
 * An autonomous OpMode. {@code @Autonomous} puts it in Driver Station's Autonomous list. Make one
 * class per auto routine, and the drive team picks which one to run.
 */
@Autonomous(name = "Example Auto")
public class ExampleAuto implements OpMode {

  private final Robot robot;

  public ExampleAuto(Robot robot) {
    this.robot = robot;
  }

  /** Runs once when the robot is enabled with this OpMode picked. */
  @Override
  public void start() {
    // Spin the example motor for 2 seconds. withTimeout() cancels it after that.
    Scheduler.getDefault()
        .schedule(
            new ExampleCommand(robot.example, Constants.Example.COMMAND_VELOCITY_RPS)
                .withTimeout(Seconds.of(2)));
  }
}
