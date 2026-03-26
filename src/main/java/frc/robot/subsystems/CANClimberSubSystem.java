// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import static frc.robot.Constants.FuelConstants.*;
import static frc.robot.Constants.ClimberConstants.*;

public class CANClimberSubSystem extends SubsystemBase {
  private final SparkMax climberMotor;
  private final RelativeEncoder climbEncoder;

private final double climberStartPosition;
  /** Creates a new CANBallSubsystem. */
  public CANClimberSubSystem() {
    // create brushed motors for each of the motors on the launcher mechanism
    climberMotor = new SparkMax(CLIMBER_MOTOR_ID, MotorType.kBrushless);
   
    // create the configuration for the feeder roller, set a current limit and apply
    // the config to the controller
    SparkMaxConfig climberConfig = new SparkMaxConfig();
    climberConfig.smartCurrentLimit(FEEDER_MOTOR_CURRENT_LIMIT);
    climberMotor.configure(climberConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    climbEncoder = climberMotor.getEncoder();
    climberStartPosition = climbEncoder.getPosition();

   }

  // A method to set the rollers to values for intaking
  public void climbUp() {
    //feederRoller.setVoltage(SmartDashboard.getNumber("Intaking feeder roller value", INTAKING_FEEDER_VOLTAGE));
    while( (climbEncoder.getPosition()  - climberStartPosition) < (maxMlimbDist_mm))
    {
    climberMotor
        .setVoltage(SmartDashboard.getNumber("Intaking intake roller value", INTAKING_INTAKE_VOLTAGE));
    }
  }

  // A method to set the rollers to values for ejecting fuel out the intake. Uses
  // the same values as intaking, but in the opposite direction.
  public void climbDown() {
    //feederRoller
      //  .setVoltage(-1 * SmartDashboard.getNumber("Intaking feeder roller value", INTAKING_FEEDER_VOLTAGE));
       while( (climbEncoder.getPosition() ) > (climberStartPosition))
    {
      climberMotor
        .setVoltage(-1 * SmartDashboard.getNumber("Intaking launcher roller value", INTAKING_INTAKE_VOLTAGE));
    }
  }


  // A method to stop the rollers
  public void stop() {
    climberMotor.set(0);
  }


  // A command factory to turn the spinUp method into a command that requires this
  // subsystem
  public Command climbUpCommand() {
    return this.run(() -> climbUp());
  }

  // A command factory to turn the launch method into a command that requires this
  // subsystem
  public Command climbDownCommand() {
    return this.run(() -> climbDown());
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
