// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.ExampleSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.MotorSubsystems;

public final class Autos {
  /** Example static factory for an autonomous command. */
  public static Command exampleAuto(ExampleSubsystem subsystem) {
    return Commands.sequence(subsystem.exampleMethodCommand(), new ExampleCommand(subsystem));
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }

  // forward 2 seconds, wait 1 second, reverse 2 seconds, stop
  public static Command motorAuto(MotorSubsystems motor){
    return Commands.sequence(
      motor.forwardCommand().withTimeout(2.0),
      Commands.waitSeconds(1.0),
      motor.reverseCommand().withTimeout(2.0),
      Commands.runOnce(motor::stop, motor)
      ).withTimeout(10.0);
  }
}
