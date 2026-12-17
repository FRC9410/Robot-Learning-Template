// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.mechanisms.ExampleMechanism;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.framework.OpModeRobot;

/**
 * The robot. It creates every mechanism and controller once, and runs the command scheduler.
 *
 * <p>What the robot does in each mode lives in OpModes (see the {@code opmodes} folder). Any class
 * in this package or below marked {@code @Teleop}, {@code @Autonomous} or {@code @Utility} shows up
 * in Driver Station's list automatically. The OpMode gets this {@code Robot} passed in, so it can
 * use the mechanisms and controllers below.
 */
public class Robot extends OpModeRobot {

  // --- Mechanisms ---
  // Create each mechanism here, once.
  public final ExampleMechanism example = new ExampleMechanism();

  // --- Controllers ---
  public final CommandGamepad driverController =
      new CommandGamepad(Constants.OI.DRIVER_CONTROLLER_PORT);

  /** Runs every 20 ms, in every mode. */
  @Override
  public void robotPeriodic() {
    // Runs the commands. Nothing command-based works without this line.
    Scheduler.getDefault().run();
  }
}
