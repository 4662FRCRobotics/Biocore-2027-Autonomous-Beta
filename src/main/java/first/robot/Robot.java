// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command2.Command;
import org.wpilib.command2.CommandScheduler;
import org.wpilib.command2.Commands;
import org.wpilib.framework.TimedRobot;

import first.robot.libraries.ConsoleBase;
import first.robot.subsystems.AutonomousSubsystem;

public class Robot extends TimedRobot {
  private Command autonomousCommand;

  public ConsoleBase m_autoConsole = new ConsoleBase(2);

  public AutonomousSubsystem m_autonomousSubsystem = new AutonomousSubsystem(this);

  public Robot() {
    configureBindings();
  }

  private void configureBindings() {}

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledStart() {}

  @Override
  public void disabledPeriodic() {
    m_autonomousSubsystem.selectAutoCommand();
  }

  @Override
  public void disabledEnd() {}

  @Override
  public void autonomousStart() {
    autonomousCommand = m_autonomousSubsystem.selectAuto();

    if (autonomousCommand != null) {
      CommandScheduler.getInstance().schedule(autonomousCommand);
    }
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void autonomousEnd() {
    if (autonomousCommand != null) {
      autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopStart() {}

  @Override
  public void teleopPeriodic() {}

  @Override
  public void teleopEnd() {}

  @Override
  public void utilityStart() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void utilityPeriodic() {}

  @Override
  public void utilityEnd() {}
}
