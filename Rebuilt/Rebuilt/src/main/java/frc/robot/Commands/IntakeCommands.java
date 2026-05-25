package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Mechanisms.Arm;    
import frc.robot.Mechanisms.Rollers;    

public class IntakeCommands {

    //mover rollers para agarrar gamepiece
    public static Command moveArmDownIntake(Arm arm, Rollers rollers){
        return Commands.run(() -> {
            arm.setArmSpeed(-0.5);
            rollers.setRollersSpeed(0.5);
        }, arm, rollers).finallyDo(() ->{
            arm.stopArm();
            rollers.stopRollers();});
    }

    public static Command rollersOut(Rollers rollers){
        return Commands.run(() -> {
            rollers.setRollersSpeed(-0.5);}, rollers).finallyDo(() ->{rollers.stopRollers();});
    }

    //mover brazo hacia arriba
    public static Command moveArmUp(Arm arm){
        return Commands.run(() -> {
            arm.setArmSpeed(0.5);}, arm).finallyDo(() ->{arm.stopArm();});
    }


}
