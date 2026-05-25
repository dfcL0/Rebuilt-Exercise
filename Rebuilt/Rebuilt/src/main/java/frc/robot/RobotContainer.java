// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
// control y comandos

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Commands.IntakeCommands;
import frc.robot.Commands.IndexCommands;
import frc.robot.Commands.OutakeCommands;
import frc.robot.Mechanisms.Arm;
import frc.robot.Mechanisms.Rollers;
import frc.robot.Mechanisms.Indexer;
import frc.robot.Mechanisms.FlyWheels;
import frc.robot.Mechanisms.Turret;
import frc.robot.Mechanisms.Hood;


public class RobotContainer {

  
  // declarar subsistemas y controles 
  private final Arm arm;    //crear brazo  
  private final Rollers rollers; //crear rollers
  private final Indexer indexer; //crear indexer
  private final FlyWheels flyWheels; //crear flywheels
  private final Turret turret; //crear turret
  private final Hood hood; //crear hood
  private final CommandXboxController driver = new CommandXboxController(0);     //crear control de Xbox para el conductor
  private final CommandXboxController operator = new CommandXboxController(1);   //crear control de Xbox



  public RobotContainer() {
    
    //crear instancias de los subsistemas
    arm = new Arm();
    rollers = new Rollers();
    indexer = new Indexer();
    flyWheels = new FlyWheels();
    turret = new Turret();
    hood = new Hood();

    configureBindings();
  }

  private void configureBindings() {

    //intake
    operator.leftTrigger().whileTrue(IntakeCommands.moveArmDownIntake(arm, rollers)); //mover el brazo hacia abajo  y rollers comen con gatillo derecho
    //arm.setDefaultCommand(IntakeCommands.manualArmMovement(arm, ()-> operator.getLeftY()*0.5)); // en caso de querer usar default
    operator.y().whileTrue(IntakeCommands.moveArmUp(arm));
    operator.x().whileTrue(IntakeCommands.rollersOut(rollers));

    //index
    operator.leftBumper().whileTrue(IndexCommands.runIndexerIn(indexer, 0.5)); //ajustar speed
    operator.rightBumper().whileTrue(IndexCommands.runIndexerOut(indexer, 0.5)); //ajustar speed

    //outake
    operator.rightTrigger().whileTrue(OutakeCommands.moveOutake(flyWheels, hood, turret, 0, 0, 0)); //controlar outake con gatillo izquierdo (ajustar valores)


  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }



}
