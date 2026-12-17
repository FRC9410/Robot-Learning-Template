package frc.robot.commands;

import frc.robot.mechanisms.ExampleMechanism;
import java.util.Set;
import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine;
import org.wpilib.command3.Mechanism;

/**
 * An example command: spins the example mechanism at a speed until the command ends.
 *
 * <p>A command is one action that runs over time. In 2027 (Commands v3) the whole command is one
 * method, {@link #run(Coroutine)}, written top to bottom like a normal program:
 *
 * <ol>
 *   <li>Code before the loop runs once when it starts.
 *   <li>The loop runs every 20 ms. {@code coroutine.yield()} means "pause here until next loop".
 *   <li>When the loop ends (or {@code run} returns), the command is finished.
 *   <li>{@link #onExit()} runs once when it stops, whether it finished or was canceled (button
 *       released, or another command took the mechanism).
 * </ol>
 */
public class ExampleCommand implements Command {

  private final ExampleMechanism example;
  private final double velocityRps;

  /**
   * @param example the mechanism this command controls
   * @param velocityRps how fast to spin, in rotations per second
   */
  public ExampleCommand(ExampleMechanism example, double velocityRps) {
    this.example = example;
    this.velocityRps = velocityRps;
  }

  @Override
  public void run(Coroutine coroutine) {
    example.setVelocity(velocityRps);

    // Keep running until something stops it (like letting go of the button).
    while (true) {
      // The TalonFX holds the speed on its own, so there's nothing to do each loop here.
      // A command that steers toward a target would update the motor here instead.

      // Every loop MUST yield. Without it, the rest of the robot code freezes.
      coroutine.yield();
    }
  }

  @Override
  public void onExit() {
    example.stop();
  }

  /** The name shown on the dashboard and in logs. */
  @Override
  public String name() {
    return "ExampleCommand";
  }

  /**
   * Every mechanism this command uses, so two commands can't control the same motor at once. Always
   * list every mechanism your command uses.
   */
  @Override
  public Set<Mechanism> requirements() {
    return Set.of(example);
  }
}
